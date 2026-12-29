package org.telegram.messenger.voip;

import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class VoIPPreNotificationService {
    public static State currentState;
    public static olc pendingCall;
    public static Intent pendingVoIP;
    private static MediaPlayer ringtonePlayer;
    private static final Object sync = new Object();
    private static Vibrator vibrator;

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static final class State implements VoIPServiceState {
        private final olc call;
        private final int currentAccount;
        private boolean destroyed;
        private final long userId;

        public State(int i, long j, olc olcVar) {
            this.currentAccount = i;
            this.userId = j;
            this.call = olcVar;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public void acceptIncomingCall() {
            VoIPPreNotificationService.answer(org.telegram.messenger.a.b);
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public void declineIncomingCall() {
            VoIPPreNotificationService.decline(org.telegram.messenger.a.b, 1);
        }

        public void destroy() {
            if (this.destroyed) {
                return;
            }
            this.destroyed = true;
            jlf jlfVar = jlf.p1;
            if (jlfVar != null) {
                jlfVar.onStateChanged(getCallState());
            }
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public final long getCallDuration() {
            return 0L;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public int getCallState() {
            return this.destroyed ? 11 : 15;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public r3c getGroupCall() {
            return null;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public ArrayList<u3c> getGroupParticipants() {
            return null;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public olc getPrivateCall() {
            return this.call;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public k2d getUser() {
            return mk7.w1(this.currentAccount).b2(Long.valueOf(this.userId));
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public boolean isCallingVideo() {
            olc olcVar = this.call;
            if (olcVar != null) {
                return olcVar.video;
            }
            return false;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public boolean isConference() {
            return false;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public boolean isOutgoing() {
            return false;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public void stopRinging() {
            VoIPPreNotificationService.stopRinging();
        }
    }

    private static void acknowledge(Context context, int i, olc olcVar, Runnable runnable) {
        if (olcVar instanceof ylc) {
            if (z21.a) {
                ug4.l("Call " + olcVar.id + " was discarded before the voip pre notification started, stopping");
            }
            pendingVoIP = null;
            pendingCall = null;
            State state = currentState;
            if (state != null) {
                state.destroy();
                return;
            }
            return;
        }
        if (!n6i.b() || n6i.a() || !((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            ibe ibeVar = new ibe();
            u8c u8cVar = new u8c();
            ibeVar.peer = u8cVar;
            u8cVar.id = olcVar.id;
            u8cVar.access_hash = olcVar.access_hash;
            ConnectionsManager.getInstance(i).sendRequest(ibeVar, new sua(context, runnable, (byte) 29), 2);
            return;
        }
        if (z21.a) {
            ug4.d("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
        }
        pendingVoIP = null;
        pendingCall = null;
        State state2 = currentState;
        if (state2 != null) {
            state2.destroy();
        }
    }

    public static void answer(Context context) {
        ug4.b("VoIPPreNotification.answer()");
        Intent intent = pendingVoIP;
        if (intent == null) {
            ug4.b("VoIPPreNotification.answer(): pending intent is not found");
            return;
        }
        currentState = null;
        intent.getIntExtra("account", t9f.w0);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().acceptIncomingCall();
        } else {
            pendingVoIP.putExtra("openFragment", true);
            if (!gyh.d("android.permission.RECORD_AUDIO") || (isVideo() && !gyh.d("android.permission.CAMERA"))) {
                try {
                    PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) VoIPPermissionActivity.class).addFlags(TLObject.FLAG_28), 1107296256).send();
                    return;
                } catch (Exception e) {
                    if (z21.a) {
                        ug4.e("Error starting permission activity", e);
                        return;
                    }
                    return;
                }
            }
            int i = Build.VERSION.SDK_INT;
            Intent intent2 = pendingVoIP;
            if (i >= 26) {
                context.startForegroundService(intent2);
            } else {
                context.startService(intent2);
            }
            pendingVoIP = null;
        }
        dismiss(context, true);
    }

    public static void decline(Context context, int i) {
        ug4.b("VoIPPreNotification.decline(" + i + ")");
        Intent intent = pendingVoIP;
        if (intent == null || pendingCall == null) {
            ug4.b("VoIPPreNotification.decline(" + i + "): pending intent or call is not found");
            return;
        }
        int intExtra = intent.getIntExtra("account", t9f.w0);
        qae qaeVar = new qae();
        u8c u8cVar = new u8c();
        qaeVar.peer = u8cVar;
        olc olcVar = pendingCall;
        u8cVar.access_hash = olcVar.access_hash;
        u8cVar.id = olcVar.id;
        byte b = 0;
        qaeVar.duration = 0;
        qaeVar.connection_id = 0L;
        if (i == 2) {
            qaeVar.reason = new rlc(b);
        } else if (i == 3) {
            qaeVar.reason = new tlc();
        } else if (i != 4) {
            qaeVar.reason = new rlc((byte) 1);
        } else {
            qaeVar.reason = new qlc();
        }
        ug4.d("discardCall " + qaeVar.reason);
        ConnectionsManager.getInstance(intExtra).sendRequest(qaeVar, new vx0(intExtra, (byte) 9), 2);
        dismiss(context, false);
    }

    public static void dismiss(Context context, boolean z) {
        ug4.b("VoIPPreNotification.dismiss()");
        pendingVoIP = null;
        pendingCall = null;
        State state = currentState;
        if (state != null) {
            state.destroy();
        }
        ((NotificationManager) context.getSystemService("notification")).cancel(203);
        stopRinging();
        if (z) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            mk7.w1(i).f4 = false;
        }
        nm.h3(new uua((byte) 17));
    }

    public static State getState() {
        return currentState;
    }

    public static boolean isVideo() {
        Intent intent = pendingVoIP;
        return intent != null && intent.getBooleanExtra(MediaStreamTrack.VIDEO_TRACK_KIND, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acknowledge$2(TLObject tLObject, TLRPC.TL_error tL_error, Context context, Runnable runnable) {
        if (z21.a) {
            ug4.l("(VoIPPreNotification) receivedCall response = " + tLObject);
        }
        if (tL_error == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (z21.a) {
            ug4.d("error on receivedCall: " + tL_error);
        }
        pendingVoIP = null;
        pendingCall = null;
        State state = currentState;
        if (state != null) {
            state.destroy();
        }
        dismiss(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acknowledge$3(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new p1b(tLObject, tL_error, context, runnable, (byte) 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$decline$4(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("(VoIPPreNotification) error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (tLObject instanceof d2d) {
            mk7.w1(i).d4((d2d) tLObject, false);
        }
        if (z21.a) {
            ug4.b("(VoIPPreNotification) phone.discardCall " + tLObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$dismiss$5() {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null && launchActivity.k1 && VoIPService.getSharedInstance() == null) {
            launchActivity.k1 = false;
            jlf jlfVar = jlf.p1;
            if (jlfVar != null) {
                jlfVar.d();
            }
            launchActivity.moveTaskToBack(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$1(Intent intent, olc olcVar, Context context, int i, long j, boolean z) {
        pendingVoIP = intent;
        pendingCall = olcVar;
        ((NotificationManager) context.getSystemService("notification")).notify(203, makeNotification(context, i, j, olcVar.id, z));
        startRinging(context, i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$startRinging$0(MediaPlayer mediaPlayer) {
        try {
            ringtonePlayer.start();
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x026b  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Notification makeNotification(Context context, int i, long j, long j2, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        String n;
        boolean z3;
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        Intent action = new Intent(context, (Class<?>) LaunchActivity.class).setAction("voip");
        Notification.Builder contentIntent = new Notification.Builder(context).setContentTitle(fj6.M0(z ? 2131742707 : 2131742710, null)).setSmallIcon(R.drawable.call).setContentIntent(PendingIntent.getActivity(context, 0, action, 301989888));
        SharedPreferences h1 = mk7.h1();
        int i5 = h1.getInt("calls_notification_channel", 0);
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("incoming_calls2" + i5);
        if (notificationChannel != null) {
            notificationManager.deleteNotificationChannel(notificationChannel.getId());
        }
        NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel("incoming_calls3" + i5);
        if (notificationChannel2 != null) {
            notificationManager.deleteNotificationChannel(notificationChannel2.getId());
        }
        NotificationChannel notificationChannel3 = notificationManager.getNotificationChannel("incoming_calls4" + i5);
        if (notificationChannel3 != null) {
            if (notificationChannel3.getImportance() >= 4 && notificationChannel3.getSound() == null) {
                z2 = false;
                if (z2) {
                    AudioAttributes build = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(2).setUsage(2).build();
                    ml.g();
                    NotificationChannel notificationChannel4 = new NotificationChannel(mob.j(i5, "incoming_calls4"), fj6.M0(2131748845, null), 4);
                    try {
                        notificationChannel4.setSound(null, build);
                        z3 = true;
                    } catch (Exception e) {
                        z3 = true;
                        ug4.g(e, true);
                    }
                    notificationChannel4.setDescription(fj6.M0(2131748844, null));
                    notificationChannel4.enableVibration(false);
                    notificationChannel4.enableLights(false);
                    notificationChannel4.setBypassDnd(z3);
                    try {
                        notificationManager.createNotificationChannel(notificationChannel4);
                    } catch (Exception e2) {
                        ug4.g(e2, z3);
                        return null;
                    }
                }
                contentIntent.setChannelId("incoming_calls4" + i5);
                Intent intent = new Intent(context, (Class<?>) VoIPActionsReceiver.class);
                intent.setAction(context.getPackageName() + ".DECLINE_CALL");
                intent.putExtra("call_id", j2);
                String M0 = fj6.M0(2131742828, null);
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24 || i2 >= 31) {
                    i3 = 0;
                } else {
                    SpannableString spannableString = new SpannableString(M0);
                    i3 = 0;
                    spannableString.setSpan(new ForegroundColorSpan(-769226), 0, spannableString.length(), 0);
                }
                PendingIntent broadcast = PendingIntent.getBroadcast(context, i3, intent, 301989888);
                Intent intent2 = new Intent(context, (Class<?>) VoIPActionsReceiver.class);
                intent2.setAction(context.getPackageName() + ".ANSWER_CALL");
                intent2.putExtra("call_id", j2);
                String M02 = fj6.M0(2131742914, null);
                if (i2 >= 24 || i2 >= 31) {
                    i4 = 0;
                } else {
                    SpannableString spannableString2 = new SpannableString(M02);
                    i4 = 0;
                    spannableString2.setSpan(new ForegroundColorSpan(-16733696), 0, spannableString2.length(), 0);
                }
                PendingIntent activity = PendingIntent.getActivity(context, i4, new Intent(context, (Class<?>) LaunchActivity.class).setAction("voip_answer").putExtra("voip_answer_token", LaunchActivity.I1), 301989888);
                contentIntent.setPriority(2);
                contentIntent.setShowWhen(i4);
                contentIntent.setColor(-13851168);
                contentIntent.setVibrate(new long[i4]);
                contentIntent.setCategory("call");
                contentIntent.setFullScreenIntent(PendingIntent.getActivity(context, i4, action, 33554432), true);
                if (b2 != null && !TextUtils.isEmpty(b2.phone)) {
                    contentIntent.addPerson("tel:" + b2.phone);
                }
                Intent intent3 = new Intent(org.telegram.messenger.a.b, (Class<?>) VoIPActionsReceiver.class);
                intent3.setAction(context.getPackageName() + ".HIDE_CALL");
                contentIntent.setDeleteIntent(PendingIntent.getBroadcast(org.telegram.messenger.a.b, 0, intent3, 167772160));
                Bitmap roundAvatarBitmap = VoIPService.getRoundAvatarBitmap(context, i, b2);
                n = jx2.n(b2);
                if (TextUtils.isEmpty(n)) {
                    n = "___";
                }
                contentIntent.setStyle(Notification.CallStyle.forIncomingCall(gb5.a().setName(n).setIcon(Icon.createWithAdaptiveBitmap(roundAvatarBitmap)).build(), broadcast, activity));
                return contentIntent.build();
            }
            if (z21.a) {
                ug4.b("User messed up the notification channel; deleting it and creating a proper one");
            }
            notificationManager.deleteNotificationChannel("incoming_calls4" + i5);
            i5++;
            h1.edit().putInt("calls_notification_channel", i5).commit();
        }
        z2 = true;
        if (z2) {
        }
        contentIntent.setChannelId("incoming_calls4" + i5);
        Intent intent4 = new Intent(context, (Class<?>) VoIPActionsReceiver.class);
        intent4.setAction(context.getPackageName() + ".DECLINE_CALL");
        intent4.putExtra("call_id", j2);
        String M03 = fj6.M0(2131742828, null);
        i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
        }
        i3 = 0;
        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, i3, intent4, 301989888);
        Intent intent22 = new Intent(context, (Class<?>) VoIPActionsReceiver.class);
        intent22.setAction(context.getPackageName() + ".ANSWER_CALL");
        intent22.putExtra("call_id", j2);
        String M022 = fj6.M0(2131742914, null);
        if (i2 >= 24) {
        }
        i4 = 0;
        PendingIntent activity2 = PendingIntent.getActivity(context, i4, new Intent(context, (Class<?>) LaunchActivity.class).setAction("voip_answer").putExtra("voip_answer_token", LaunchActivity.I1), 301989888);
        contentIntent.setPriority(2);
        contentIntent.setShowWhen(i4);
        contentIntent.setColor(-13851168);
        contentIntent.setVibrate(new long[i4]);
        contentIntent.setCategory("call");
        contentIntent.setFullScreenIntent(PendingIntent.getActivity(context, i4, action, 33554432), true);
        if (b2 != null) {
            contentIntent.addPerson("tel:" + b2.phone);
        }
        Intent intent32 = new Intent(org.telegram.messenger.a.b, (Class<?>) VoIPActionsReceiver.class);
        intent32.setAction(context.getPackageName() + ".HIDE_CALL");
        contentIntent.setDeleteIntent(PendingIntent.getBroadcast(org.telegram.messenger.a.b, 0, intent32, 167772160));
        Bitmap roundAvatarBitmap2 = VoIPService.getRoundAvatarBitmap(context, i, b2);
        n = jx2.n(b2);
        if (TextUtils.isEmpty(n)) {
        }
        contentIntent.setStyle(Notification.CallStyle.forIncomingCall(gb5.a().setName(n).setIcon(Icon.createWithAdaptiveBitmap(roundAvatarBitmap2)).build(), broadcast2, activity2));
        return contentIntent.build();
    }

    public static boolean open(Context context) {
        if (VoIPService.getSharedInstance() != null) {
            return true;
        }
        Intent intent = pendingVoIP;
        if (intent == null || pendingCall == null) {
            return false;
        }
        intent.getIntExtra("account", t9f.w0);
        pendingVoIP.putExtra("openFragment", true);
        pendingVoIP.putExtra("accept", false);
        int i = Build.VERSION.SDK_INT;
        Intent intent2 = pendingVoIP;
        if (i >= 26) {
            context.startForegroundService(intent2);
        } else {
            context.startService(intent2);
        }
        pendingVoIP = null;
        dismiss(context, true);
        return true;
    }

    public static void show(Context context, Intent intent, olc olcVar) {
        ug4.b("VoIPPreNotification.show()");
        if (olcVar == null || intent == null) {
            dismiss(context, false);
            ug4.b("VoIPPreNotification.show(): call or intent is null");
            return;
        }
        olc olcVar2 = pendingCall;
        if (olcVar2 == null || olcVar2.id != olcVar.id) {
            dismiss(context, false);
            pendingVoIP = intent;
            pendingCall = olcVar;
            int intExtra = intent.getIntExtra("account", t9f.w0);
            long longExtra = intent.getLongExtra("user_id", 0L);
            boolean z = olcVar.video;
            currentState = new State(intExtra, longExtra, olcVar);
            acknowledge(context, intExtra, olcVar, new dmf(intent, olcVar, context, intExtra, longExtra, z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e1 A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:11:0x0030, B:13:0x0034, B:16:0x0036, B:18:0x004f, B:21:0x0057, B:23:0x0069, B:25:0x0082, B:27:0x00a0, B:28:0x00cf, B:30:0x00e1, B:34:0x00fd, B:36:0x0103, B:38:0x0111, B:41:0x0128, B:43:0x013c, B:44:0x0156, B:47:0x0153, B:52:0x010b, B:54:0x00f2, B:56:0x0087, B:58:0x008b, B:60:0x0095, B:61:0x009b, B:62:0x007a, B:64:0x00c3, B:66:0x00ca, B:67:0x0053), top: B:10:0x0030, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013c A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:11:0x0030, B:13:0x0034, B:16:0x0036, B:18:0x004f, B:21:0x0057, B:23:0x0069, B:25:0x0082, B:27:0x00a0, B:28:0x00cf, B:30:0x00e1, B:34:0x00fd, B:36:0x0103, B:38:0x0111, B:41:0x0128, B:43:0x013c, B:44:0x0156, B:47:0x0153, B:52:0x010b, B:54:0x00f2, B:56:0x0087, B:58:0x008b, B:60:0x0095, B:61:0x009b, B:62:0x007a, B:64:0x00c3, B:66:0x00ca, B:67:0x0053), top: B:10:0x0030, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0153 A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:11:0x0030, B:13:0x0034, B:16:0x0036, B:18:0x004f, B:21:0x0057, B:23:0x0069, B:25:0x0082, B:27:0x00a0, B:28:0x00cf, B:30:0x00e1, B:34:0x00fd, B:36:0x0103, B:38:0x0111, B:41:0x0128, B:43:0x013c, B:44:0x0156, B:47:0x0153, B:52:0x010b, B:54:0x00f2, B:56:0x0087, B:58:0x008b, B:60:0x0095, B:61:0x009b, B:62:0x007a, B:64:0x00c3, B:66:0x00ca, B:67:0x0053), top: B:10:0x0030, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2 A[Catch: all -> 0x015a, TryCatch #0 {, blocks: (B:11:0x0030, B:13:0x0034, B:16:0x0036, B:18:0x004f, B:21:0x0057, B:23:0x0069, B:25:0x0082, B:27:0x00a0, B:28:0x00cf, B:30:0x00e1, B:34:0x00fd, B:36:0x0103, B:38:0x0111, B:41:0x0128, B:43:0x013c, B:44:0x0156, B:47:0x0153, B:52:0x010b, B:54:0x00f2, B:56:0x0087, B:58:0x008b, B:60:0x0095, B:61:0x009b, B:62:0x007a, B:64:0x00c3, B:66:0x00ca, B:67:0x0053), top: B:10:0x0030, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void startRinging(Context context, int i, long j) {
        int i2;
        int i3;
        String string;
        Uri parse;
        boolean z;
        SharedPreferences sharedPreferences = mk7.w1(i).c4;
        AudioManager audioManager = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        boolean z2 = audioManager.getRingerMode() != 0;
        boolean isWiredHeadsetOn = audioManager.isWiredHeadsetOn();
        if (z2 && ringtonePlayer == null) {
            synchronized (sync) {
                if (ringtonePlayer != null) {
                    return;
                }
                MediaPlayer mediaPlayer = new MediaPlayer();
                ringtonePlayer = mediaPlayer;
                mediaPlayer.setOnPreparedListener(new cmf());
                ringtonePlayer.setLooping(true);
                MediaPlayer mediaPlayer2 = ringtonePlayer;
                if (isWiredHeadsetOn) {
                    mediaPlayer2.setAudioStreamType(0);
                } else {
                    mediaPlayer2.setAudioStreamType(2);
                }
                try {
                    if (sharedPreferences.getBoolean("custom_" + j, false)) {
                        string = sharedPreferences.getString("ringtone_path_" + j, null);
                    } else {
                        string = sharedPreferences.getString("CallsRingtonePath", null);
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    MediaPlayer mediaPlayer3 = ringtonePlayer;
                    if (mediaPlayer3 != null) {
                        mediaPlayer3.release();
                        ringtonePlayer = null;
                    }
                }
                if (string == null) {
                    parse = RingtoneManager.getDefaultUri(1);
                } else {
                    Uri uri = Settings.System.DEFAULT_RINGTONE_URI;
                    if (uri == null || !string.equalsIgnoreCase(uri.getPath())) {
                        parse = Uri.parse(string);
                        z = false;
                        ug4.b("start ringtone with " + z + " " + parse);
                        ringtonePlayer.setDataSource(context, parse);
                        ringtonePlayer.prepareAsync();
                        if (sharedPreferences.getBoolean("custom_" + j, false)) {
                            i2 = sharedPreferences.getInt("vibrate_calls", 0);
                        } else {
                            i2 = sharedPreferences.getInt("calls_vibrate_" + j, 0);
                        }
                        if ((i2 != 2 && i2 != 4 && (audioManager.getRingerMode() == 1 || audioManager.getRingerMode() == 2)) || (i2 == 4 && audioManager.getRingerMode() == 1)) {
                            vibrator = (Vibrator) context.getSystemService("vibrator");
                            long[] jArr = {0, i2 == 1 ? 350L : i2 == 3 ? 1400L : 700L, 500};
                            i3 = Build.VERSION.SDK_INT;
                            Vibrator vibrator2 = vibrator;
                            if (i3 >= 33) {
                                vibrator2.vibrate(VibrationEffect.createWaveform(jArr, 0), new VibrationAttributes.Builder().setUsage(33).build());
                            } else {
                                vibrator2.vibrate(jArr, 0);
                            }
                        }
                    }
                    parse = RingtoneManager.getDefaultUri(1);
                }
                z = true;
                ug4.b("start ringtone with " + z + " " + parse);
                ringtonePlayer.setDataSource(context, parse);
                ringtonePlayer.prepareAsync();
                if (sharedPreferences.getBoolean("custom_" + j, false)) {
                }
                if (i2 != 2) {
                    vibrator = (Vibrator) context.getSystemService("vibrator");
                    long[] jArr2 = {0, i2 == 1 ? 350L : i2 == 3 ? 1400L : 700L, 500};
                    i3 = Build.VERSION.SDK_INT;
                    Vibrator vibrator22 = vibrator;
                    if (i3 >= 33) {
                    }
                }
                vibrator = (Vibrator) context.getSystemService("vibrator");
                long[] jArr22 = {0, i2 == 1 ? 350L : i2 == 3 ? 1400L : 700L, 500};
                i3 = Build.VERSION.SDK_INT;
                Vibrator vibrator222 = vibrator;
                if (i3 >= 33) {
                }
            }
        }
    }

    public static void stopRinging() {
        synchronized (sync) {
            MediaPlayer mediaPlayer = ringtonePlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                ringtonePlayer.release();
                ringtonePlayer = null;
            }
        }
        Vibrator vibrator2 = vibrator;
        if (vibrator2 != null) {
            vibrator2.cancel();
            vibrator = null;
        }
    }
}
