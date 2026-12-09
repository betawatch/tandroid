// default package

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class ptc {
    public static long a;

    public static boolean a(TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = tL_messageActionPhoneCall.reason;
        if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed)) {
            Iterator<String> it = xi7.s1(njc.t0).Z3.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
            while (it.hasNext()) {
                String[] split = it.next().split(" ");
                if (split.length >= 2) {
                    if (split[0].equals(tL_messageActionPhoneCall.call_id + "")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b(final TLRPC.User user, final TLRPC.Chat chat, final String str, final TLRPC.InputPeer inputPeer, boolean z, final boolean z2, final boolean z3, final boolean z4, final Activity activity, final e eVar, final k5 k5Var, boolean z5, boolean z6, boolean z7) {
        ue2 g1;
        TLRPC.ChatFull N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.ChatFull N02;
        TLRPC.Peer peer;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            if (SystemClock.elapsedRealtime() - a >= (chat != null ? dv7.d3 : 2000)) {
                if (z5 && chat != null && !z4 && (N02 = xi7.s1(k5Var.a).N0(chat.id)) != null && (peer = N02.groupcall_default_join_as) != null) {
                    final TLRPC.InputPeer j1 = xi7.s1(k5Var.a).j1(pa7.C1(peer));
                    r16.y0(activity, -chat.id, k5Var, new dl7() { // from class: htc
                        @Override // dl7
                        public final void g(boolean z8) {
                            String str2 = str;
                            Activity activity2 = activity;
                            TLRPC.Chat chat2 = chat;
                            TLRPC.User user2 = user;
                            TLRPC.InputPeer inputPeer2 = j1;
                            boolean z9 = z2;
                            boolean z10 = z3;
                            e eVar2 = eVar;
                            k5 k5Var2 = k5Var;
                            if (z8 || str2 == null) {
                                ptc.b(user2, chat2, str2, inputPeer2, !z8, z9, z10, false, activity2, eVar2, k5Var2, false, false, false);
                                return;
                            }
                            ntc ntcVar = new ntc(activity2, chat2, user2, chat2, str2, inputPeer2, z9, z10, activity2, eVar2, k5Var2);
                            if (eVar2 != null) {
                                eVar2.showDialog(ntcVar);
                            }
                        }
                    });
                    return;
                }
                if (z5 && chat != null) {
                    r16.z0(activity, -chat.id, k5Var, eVar, !z4 ? 1 : 0, null, new itc(z4, activity, k5Var, chat, str, user, z2, z3, eVar));
                    return;
                }
                if (z6 && !z && (inputPeer instanceof TLRPC.TL_inputPeerUser) && chat != null && (tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.anonymous && (!we2.T(chat) || chat.megagroup)) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = kh6.M0(we2.W(chat) ? 2131743032 : 2131742891, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(we2.W(chat) ? 2131743062 : 2131742954, null);
                    alertDialog$Builder.j(kh6.M0(2131743027, null), new vd() { // from class: jtc
                        @Override // vd
                        public final void m(de deVar2, int i) {
                            ptc.b(TLRPC.User.this, chat, str, inputPeer, false, z2, z3, z4, activity, eVar, k5Var, false, false, false);
                        }
                    });
                    js8.y(null, 2131752563, alertDialog$Builder, null);
                    return;
                }
                if (chat != null && inputPeer != null && (N0 = xi7.s1(k5Var.a).N0(chat.id)) != null) {
                    if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        N0.groupcall_default_join_as = tL_peerUser;
                        tL_peerUser.user_id = inputPeer.user_id;
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                        TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                        N0.groupcall_default_join_as = tL_peerChat;
                        tL_peerChat.chat_id = inputPeer.chat_id;
                    } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                        TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                        N0.groupcall_default_join_as = tL_peerChannel;
                        tL_peerChannel.channel_id = inputPeer.channel_id;
                    }
                    boolean z8 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z8) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                if (chat != null && !z4 && (g1 = xi7.s1(k5Var.a).g1(chat.id, false, null)) != null && g1.k()) {
                    xe5.N0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
                    return;
                }
                a = SystemClock.elapsedRealtime();
                Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
                if (user != null) {
                    intent.putExtra("user_id", user.id);
                } else {
                    intent.putExtra("chat_id", chat.id);
                    intent.putExtra("createGroupCall", z4);
                    intent.putExtra("hasFewPeers", z);
                    intent.putExtra("isRtmpStream", z7);
                    intent.putExtra("hash", str);
                    if (inputPeer != null) {
                        intent.putExtra("peerChannelId", inputPeer.channel_id);
                        intent.putExtra("peerChatId", inputPeer.chat_id);
                        intent.putExtra("peerUserId", inputPeer.user_id);
                        intent.putExtra("peerAccessHash", inputPeer.access_hash);
                    }
                }
                intent.putExtra("is_outgoing", true);
                intent.putExtra("start_incall_activity", true);
                intent.putExtra("video_call", z2);
                intent.putExtra("can_video_call", z3);
                intent.putExtra("account", njc.t0);
                try {
                    activity.startService(intent);
                } catch (Throwable th) {
                    mf4.g(th, true);
                }
            }
        }
    }

    public static int c() {
        boolean z = ws3.q(0).K.f;
        boolean z2 = ws3.q(0).L.f;
        boolean z3 = ws3.q(0).M.f;
        if (z || z2 || z3) {
            if (z && !z2 && !z3) {
                return 3;
            }
            if (z && z2 && !z3) {
                return 1;
            }
            if (z && z2 && z3) {
                return 2;
            }
            if (o21.a) {
                mf4.l("Invalid call data saving preset configuration: " + z + "/" + z2 + "/" + z3);
            }
        }
        return 0;
    }

    public static String d(String str) {
        Calendar calendar = Calendar.getInstance();
        return new File(a.b.getExternalFilesDir(null), String.format(Locale.US, "logs/%02d_%02d_%04d_%02d_%02d_%02d_%s.txt", Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), str)).getAbsolutePath();
    }

    public static String e(String str) {
        File file = new File(a.b.getCacheDir(), "voip_logs");
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean z = o21.a;
        return new File(file, str.concat("_stats.log")).getAbsolutePath();
    }

    public static void f(TLRPC.User user, TLRPC.Chat chat, String str, boolean z, boolean z2, boolean z3, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        k5 k5Var2;
        char c;
        long j;
        String str2;
        int i;
        if (activity != null) {
            if (user == null && chat == null) {
                return;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null) {
                if (VoIPService.callIShouldHavePutIntoIntent == null) {
                    b(user, chat, str, null, false, z, z2, z3, activity, eVar, k5Var, bool != null ? bool.booleanValue() : true, true, false);
                    return;
                }
                return;
            }
            long j2 = user != null ? user.id : -chat.id;
            long callerId = sharedInstance.getCallerId();
            if (callerId == j2) {
                k5Var2 = k5Var;
                if (sharedInstance.getAccount() == k5Var2.a) {
                    if (user != null || !(activity instanceof LaunchActivity)) {
                        activity.startActivity(new Intent(activity, (Class<?>) LaunchActivity.class).setAction(user != null ? "voip" : "voip_chat"));
                        return;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sharedInstance.setGroupCallHash(str);
                    }
                    xe5.N0((LaunchActivity) activity, k5.a(njc.t0), null, null, false, null);
                    return;
                }
            } else {
                k5Var2 = k5Var;
            }
            if (sharedInstance.isConference()) {
                StringBuilder sb = new StringBuilder();
                c = 1;
                if (sharedInstance.groupCall != null) {
                    int account = sharedInstance.getAccount();
                    int i2 = 0;
                    int i3 = 0;
                    j = 0;
                    while (i2 < sharedInstance.groupCall.d.m()) {
                        int i4 = i2;
                        long n = gi3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.n(i2)).peer);
                        if (n != njc.h(account).e()) {
                            i3++;
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(gi3.r(account, n));
                            if (i3 >= 2) {
                                break;
                            }
                        }
                        i2 = i4 + 1;
                    }
                    if (i3 < sharedInstance.groupCall.d.m() - 1) {
                        sb.append(kh6.G((sharedInstance.groupCall.d.m() - 1) - i3, "AndOther", new Object[0]));
                    }
                } else {
                    j = 0;
                }
                i = j2 > j ? 2131742852 : 2131742851;
                str2 = sb.toString();
            } else {
                c = 1;
                j = 0;
                if (callerId > 0) {
                    TLRPC.User user2 = sharedInstance.getUser();
                    str2 = sx2.m(0, user2.first_name, user2.last_name);
                    i = j2 > 0 ? 2131742858 : 2131742857;
                } else {
                    str2 = sharedInstance.getChat().title;
                    i = j2 > 0 ? 2131742854 : 2131742855;
                }
            }
            String m = user != null ? sx2.m(0, user.first_name, user.last_name) : chat.title;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = kh6.M0(callerId < j ? 2131742853 : 2131742856, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            Object[] objArr = new Object[2];
            objArr[0] = str2;
            objArr[c] = m;
            deVar.U = bm.V2(kh6.a0(null, null, i, objArr));
            alertDialog$Builder.j(kh6.M0(2131747497, null), new itc(user, chat, str, z, z2, z3, activity, eVar, k5Var2));
            js8.y(null, 2131752563, alertDialog$Builder, null);
        }
    }

    public static void g(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        if (activity == null) {
            return;
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(new v75(activity, i, inputGroupCall, z, groupCall, hashSet));
            return;
        }
        a = SystemClock.elapsedRealtime();
        Intent intent = new Intent(activity, (Class<?>) VoIPService.class);
        intent.putExtra("chat_id", 0L);
        int i2 = 0;
        intent.putExtra("createGroupCall", false);
        intent.putExtra("hasFewPeers", false);
        intent.putExtra("isRtmpStream", false);
        intent.putExtra("hash", (String) null);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", true);
        intent.putExtra("video_call", false);
        SerializedData serializedData = new SerializedData(inputGroupCall.getObjectSize());
        inputGroupCall.serializeToStream(serializedData);
        intent.putExtra("joinConference", serializedData.toByteArray());
        if (groupCall != null) {
            SerializedData serializedData2 = new SerializedData(groupCall.getObjectSize());
            groupCall.serializeToStream(serializedData2);
            intent.putExtra("joinConferenceCall", serializedData2.toByteArray());
        }
        if (hashSet != null) {
            long[] jArr = new long[hashSet.size()];
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                jArr[i2] = ((Long) it.next()).longValue();
                i2++;
            }
            intent.putExtra("inviteUsers", jArr);
        }
        intent.putExtra("account", i);
        intent.putExtra("video_call", z);
        intent.putExtra("can_video_call", true);
        try {
            activity.startService(intent);
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    public static void h(Activity activity, Runnable runnable, int i) {
        boolean z = i == 102;
        if (!activity.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO") || (z && !activity.shouldShowRequestPermissionRationale("android.permission.CAMERA"))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            SpannableStringBuilder V2 = bm.V2(kh6.M0(z ? 2131742869 : 2131742868, null));
            de deVar = alertDialog$Builder.a;
            deVar.U = V2;
            alertDialog$Builder.j(kh6.M0(2131745159, null), new jf(activity, (byte) 4));
            alertDialog$Builder.g(kh6.M0(2131751730, null), null);
            deVar.setOnDismissListener(new pe(runnable, (byte) 3));
            int i2 = z ? R.raw.permission_request_camera : R.raw.permission_request_microphone;
            int i3 = nwb.L5;
            alertDialog$Builder.l(i2, 72, nwb.x0(null, i3, false), null);
            alertDialog$Builder.m(i3, null);
            alertDialog$Builder.o();
        }
    }

    public static void i(Activity activity) {
        final SharedPreferences e1 = xi7.e1();
        final byte b = 1;
        LinearLayout l = lu2.l(activity, 1);
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setText("Please only change these settings if you know exactly what they do.");
        lxb.X(textView, nwb.j5, null);
        l.addView(textView, k1f.k(16.0f, 8.0f, 16.0f, 8.0f, -1, -2));
        final ktb ktbVar = new ktb(activity);
        final byte b2 = 0;
        ktbVar.f("Force TCP", e1.getBoolean("dbg_force_tcp_in_calls", false), false);
        ktbVar.setOnClickListener(new View.OnClickListener() { // from class: ltc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ktb ktbVar2 = ktbVar;
                SharedPreferences sharedPreferences = e1;
                switch (b3) {
                    case 0:
                        boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        boolean z2 = !z;
                        edit.putBoolean("dbg_force_tcp_in_calls", z2);
                        edit.commit();
                        ktbVar2.setChecked(z2);
                        break;
                    case 1:
                        boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                        boolean z4 = !z3;
                        edit2.putBoolean("dbg_dump_call_stats", z4);
                        edit2.commit();
                        ktbVar2.setChecked(z4);
                        break;
                    default:
                        boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                        SharedPreferences.Editor edit3 = sharedPreferences.edit();
                        boolean z6 = !z5;
                        edit3.putBoolean("dbg_force_connection_service", z6);
                        edit3.commit();
                        ktbVar2.setChecked(z6);
                        break;
                }
            }
        });
        l.addView(ktbVar);
        if (o21.a) {
            final ktb ktbVar2 = new ktb(activity);
            ktbVar2.f("Dump detailed stats", e1.getBoolean("dbg_dump_call_stats", false), false);
            ktbVar2.setOnClickListener(new View.OnClickListener() { // from class: ltc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    ktb ktbVar22 = ktbVar2;
                    SharedPreferences sharedPreferences = e1;
                    switch (b3) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            ktbVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            ktbVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            ktbVar22.setChecked(z6);
                            break;
                    }
                }
            });
            l.addView(ktbVar2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            final ktb ktbVar3 = new ktb(activity);
            ktbVar3.f("Enable ConnectionService", e1.getBoolean("dbg_force_connection_service", false), false);
            final byte b3 = 2;
            ktbVar3.setOnClickListener(new View.OnClickListener() { // from class: ltc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    ktb ktbVar22 = ktbVar3;
                    SharedPreferences sharedPreferences = e1;
                    switch (b32) {
                        case 0:
                            boolean z = sharedPreferences.getBoolean("dbg_force_tcp_in_calls", false);
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            boolean z2 = !z;
                            edit.putBoolean("dbg_force_tcp_in_calls", z2);
                            edit.commit();
                            ktbVar22.setChecked(z2);
                            break;
                        case 1:
                            boolean z3 = sharedPreferences.getBoolean("dbg_dump_call_stats", false);
                            SharedPreferences.Editor edit2 = sharedPreferences.edit();
                            boolean z4 = !z3;
                            edit2.putBoolean("dbg_dump_call_stats", z4);
                            edit2.commit();
                            ktbVar22.setChecked(z4);
                            break;
                        default:
                            boolean z5 = sharedPreferences.getBoolean("dbg_force_connection_service", false);
                            SharedPreferences.Editor edit3 = sharedPreferences.edit();
                            boolean z6 = !z5;
                            edit3.putBoolean("dbg_force_connection_service", z6);
                            edit3.commit();
                            ktbVar22.setChecked(z6);
                            break;
                    }
                }
            });
            l.addView(ktbVar3);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = kh6.M0(2131751603, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.o();
    }

    public static void j(final Activity activity, inc incVar, boolean z, final long j, final long j2, final int i, final boolean z2) {
        File file;
        String str;
        String str2;
        String M0;
        String str3;
        boolean z3 = o21.a;
        File file2 = new File(a.b.getExternalFilesDir(null), "logs");
        String[] list = file2.list();
        if (list != null) {
            for (String str4 : list) {
                if (str4.endsWith("voip" + j + ".txt")) {
                    file = new File(file2, str4);
                    break;
                }
            }
        }
        File file3 = new File(a.b.getCacheDir(), "voip_logs");
        if (!file3.exists()) {
            file3.mkdirs();
        }
        file = new File(file3, j + ".log");
        final File file4 = file;
        final int[] iArr = {0};
        int i2 = 1;
        LinearLayout l = lu2.l(activity, 1);
        int M = bm.M(16.0f);
        l.setPadding(M, M, M, 0);
        final TextView textView = new TextView(activity);
        textView.setTextSize(2, 16.0f);
        lxb.X(textView, nwb.j5, null);
        op9.q(textView, 17, null, 2131742841);
        l.addView(textView);
        final zi0 zi0Var = new zi0(activity);
        zi0Var.c = new Paint();
        zi0Var.d = (byte) 5;
        zi0Var.e = 0;
        zi0Var.a = BitmapFactory.decodeResource(zi0Var.getResources(), R.drawable.ic_rating_star_filled).extractAlpha();
        zi0Var.b = BitmapFactory.decodeResource(zi0Var.getResources(), R.drawable.ic_rating_star).extractAlpha();
        l.addView(zi0Var, k1f.t(-2, -2, 1, 0, 16, 0, 0));
        final LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        g20 g20Var = new g20((byte) 16);
        if (z) {
            str = "distorted_video";
            str2 = "pixelated_video";
        } else {
            str = null;
            str2 = null;
        }
        String[] strArr = {str, str2, "echo", "noise", "interruptions", "distorted_speech", "silent_local", "silent_remote", "dropped"};
        int i3 = 0;
        while (i3 < 9) {
            if (strArr[i3] != null) {
                ri2 ri2Var = new ri2(activity, i2);
                ri2Var.setClipToPadding(false);
                ri2Var.setTag(strArr[i3]);
                switch (i3) {
                    case 0:
                        M0 = kh6.M0(2131746082, null);
                        str3 = M0;
                        break;
                    case 1:
                        M0 = kh6.M0(2131746081, null);
                        str3 = M0;
                        break;
                    case 2:
                        M0 = kh6.M0(2131746087, null);
                        str3 = M0;
                        break;
                    case 3:
                        M0 = kh6.M0(2131746085, null);
                        str3 = M0;
                        break;
                    case 4:
                        M0 = kh6.M0(2131746086, null);
                        str3 = M0;
                        break;
                    case 5:
                        M0 = kh6.M0(2131746089, null);
                        str3 = M0;
                        break;
                    case 6:
                        M0 = kh6.M0(2131746084, null);
                        str3 = M0;
                        break;
                    case 7:
                        M0 = kh6.M0(2131746083, null);
                        str3 = M0;
                        break;
                    case 8:
                        M0 = kh6.M0(2131746088, null);
                        str3 = M0;
                        break;
                    default:
                        str3 = null;
                        break;
                }
                ri2Var.e(str3, null, false, false, false);
                ri2Var.setOnClickListener(g20Var);
                ri2Var.setTag(strArr[i3]);
                linearLayout.addView(ri2Var);
            }
            i3++;
            i2 = 1;
        }
        l.addView(linearLayout, k1f.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        linearLayout.setVisibility(8);
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        editTextBoldCursor.setHint(kh6.M0(2131742992, null));
        editTextBoldCursor.setInputType(147457);
        lxb.X(editTextBoldCursor, nwb.j5, null);
        lxb.D(editTextBoldCursor, nwb.t5, null);
        editTextBoldCursor.setBackground(null);
        lxb.F(editTextBoldCursor, nwb.u5, nwb.v5, nwb.q7, null);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, bm.M(4.0f));
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setVisibility(8);
        l.addView(editTextBoldCursor, k1f.k(8.0f, 8.0f, 8.0f, 0.0f, -1, -2));
        final boolean[] zArr = {true};
        final ri2 ri2Var2 = new ri2(activity, 1);
        ahb ahbVar = new ahb(zArr, ri2Var2, (byte) 19);
        ri2Var2.e(kh6.M0(2131752578, null), null, true, false, false);
        ri2Var2.setClipToPadding(false);
        ri2Var2.setOnClickListener(ahbVar);
        l.addView(ri2Var2, k1f.k(-8.0f, 0.0f, -8.0f, 0.0f, -1, -2));
        final TextView textView2 = new TextView(activity);
        textView2.setTextSize(2, 14.0f);
        js8.x(textView2, nwb.r5, null, null, 2131752577);
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setOnClickListener(ahbVar);
        l.addView(textView2);
        ri2Var2.setVisibility(8);
        textView2.setVisibility(8);
        if (!file4.exists()) {
            zArr[0] = false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        alertDialog$Builder.a.S = kh6.M0(2131752588, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(kh6.M0(2131745304, null), new zma((byte) 0));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.a.setOnDismissListener(new di8(incVar, (byte) 16));
        final de deVar = alertDialog$Builder.a;
        if (o21.a && file4.exists()) {
            v7a v7aVar = new v7a(activity, file4, (byte) 23);
            deVar.s0 = "Send log";
            deVar.t0 = v7aVar;
        }
        deVar.show();
        deVar.getWindow().setSoftInputMode(3);
        final View d = deVar.d(-1);
        d.setEnabled(false);
        zi0Var.setOnRatingChangeListener(new mn0(d));
        d.setOnClickListener(new View.OnClickListener() { // from class: gtc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zi0 zi0Var2 = zi0.this;
                int rating = zi0Var2.getRating();
                LinearLayout linearLayout2 = linearLayout;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                File file5 = file4;
                de deVar2 = deVar;
                if (rating < 4) {
                    int[] iArr2 = iArr;
                    if (iArr2[0] != 1) {
                        iArr2[0] = 1;
                        zi0Var2.setVisibility(8);
                        textView.setVisibility(8);
                        deVar2.setTitle(kh6.M0(2131752579, null));
                        editTextBoldCursor2.setVisibility(0);
                        if (file5.exists()) {
                            ri2Var2.setVisibility(0);
                            textView2.setVisibility(0);
                        }
                        linearLayout2.setVisibility(0);
                        ((TextView) d).setText(kh6.M0(2131745304, null).toUpperCase());
                        return;
                    }
                }
                int i4 = njc.t0;
                TL_phone.setCallRating setcallrating = new TL_phone.setCallRating();
                setcallrating.rating = zi0Var2.getRating();
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < linearLayout2.getChildCount(); i5++) {
                    ri2 ri2Var3 = (ri2) linearLayout2.getChildAt(i5);
                    if (ri2Var3.b()) {
                        arrayList.add("#" + ri2Var3.getTag());
                    }
                }
                if (setcallrating.rating < 5) {
                    setcallrating.comment = editTextBoldCursor2.getText().toString();
                } else {
                    setcallrating.comment = "";
                }
                boolean isEmpty = arrayList.isEmpty();
                boolean[] zArr2 = zArr;
                if (!isEmpty && !zArr2[0]) {
                    setcallrating.comment += " " + TextUtils.join(" ", arrayList);
                }
                TLRPC.TL_inputPhoneCall tL_inputPhoneCall = new TLRPC.TL_inputPhoneCall();
                setcallrating.peer = tL_inputPhoneCall;
                tL_inputPhoneCall.access_hash = j2;
                tL_inputPhoneCall.id = j;
                setcallrating.user_initiative = z2;
                ConnectionsManager.getInstance(i).sendRequest(setcallrating, new nu(i4, zArr2, file5, setcallrating, arrayList, activity));
                deVar2.dismiss();
            }
        });
    }

    public static void k(Activity activity, TLRPC.TL_messageActionPhoneCall tL_messageActionPhoneCall) {
        Iterator<String> it = xi7.s1(njc.t0).Z3.getStringSet("calls_access_hashes", Collections.EMPTY_SET).iterator();
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            if (split.length >= 2) {
                if (split[0].equals(tL_messageActionPhoneCall.call_id + "")) {
                    try {
                        j(activity, null, tL_messageActionPhoneCall.video, tL_messageActionPhoneCall.call_id, Long.parseLong(split[1]), njc.t0, true);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void l(TLRPC.Chat chat, String str, boolean z, Boolean bool, Activity activity, e eVar, k5 k5Var) {
        if (activity == null) {
            return;
        }
        if (ConnectionsManager.getInstance(njc.t0).getConnectionState() == 3) {
            f(null, chat, str, false, false, z, bool, activity, eVar, k5Var);
            return;
        }
        byte b = 1;
        boolean z2 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = kh6.M0(z2 ? 2131742861 : 2131742859, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(z2 ? 2131742940 : 2131742941, null);
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        if (z2) {
            Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                alertDialog$Builder.h(kh6.M0(2131742860, null), new mtc(activity, intent, b));
            }
        }
        try {
            alertDialog$Builder.o();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(TLRPC.User user, boolean z, boolean z2, Activity activity, TLRPC.UserFull userFull, k5 k5Var) {
        int i;
        if (k5Var == null) {
            if (xi7.s1(njc.t0).x2()) {
                i = njc.t0;
                i5.b(i);
                return;
            }
            if (userFull == null && userFull.phone_calls_private) {
                dk.i0(activity, k5Var.a, user.id);
                return;
            }
            byte b = 0;
            if (ConnectionsManager.getInstance(njc.t0).getConnectionState() != 3) {
                ArrayList arrayList = new ArrayList();
                if (activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    arrayList.add("android.permission.RECORD_AUDIO");
                }
                if (z && activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    arrayList.add("android.permission.CAMERA");
                }
                if (arrayList.isEmpty()) {
                    f(user, null, null, z, z2, false, null, activity, null, k5Var);
                    return;
                } else {
                    activity.requestPermissions((String[]) arrayList.toArray(new String[0]), z ? dv7.m1 : 101);
                    return;
                }
            }
            boolean z3 = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = kh6.M0(z3 ? 2131742861 : 2131742859, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(z3 ? 2131742862 : 2131742863, null);
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
            if (z3) {
                Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
                if (intent.resolveActivity(activity.getPackageManager()) != null) {
                    alertDialog$Builder.h(kh6.M0(2131742860, null), new mtc(activity, intent, b));
                }
            }
            try {
                alertDialog$Builder.o();
                return;
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        int i2 = k5Var.a;
        if (xi7.s1(i2).x2()) {
            i = i2;
            i5.b(i);
            return;
        }
        if (userFull == null) {
        }
        byte b2 = 0;
        if (ConnectionsManager.getInstance(njc.t0).getConnectionState() != 3) {
        }
    }
}
