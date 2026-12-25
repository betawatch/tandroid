package org.telegram.messenger;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.RemoteControlClient;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class MusicPlayerService extends Service implements r28 {
    public static final boolean s;
    public static ma7 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final ut r = new ut(2);

    static {
        s = Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(cn.n1("ro.miui.ui.version.code"));
    }

    public static int b(int i) {
        return (Build.VERSION.SDK_INT >= 31 || !wqf.b()) ? i : i & (-100663297);
    }

    public static float d(qh7 qh7Var, boolean z) {
        if (!z) {
            return 0.0f;
        }
        if (qh7Var == null) {
            return 1.0f;
        }
        if (qh7.d5(qh7Var.k) || qh7Var.s4()) {
            return MediaController.x().t0;
        }
        return 1.0f;
    }

    public static void g() {
        if (w != null) {
            int i = xwa.O0;
            w.z0(i != 1 ? i != 2 ? 0 : 1 : 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x055d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(qh7 qh7Var, boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap c;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        String str;
        long j;
        String str2;
        String str3;
        y20 y20Var;
        int i;
        String str4;
        String str5;
        ma7 ma7Var;
        y20 y20Var2;
        String str6;
        Bitmap bitmap3;
        int i2;
        String C1 = qh7Var.C1(true);
        String A1 = qh7Var.A1(true);
        y20 y20Var3 = MediaController.x().H0;
        Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
        if (qh7Var.U3()) {
            intent.setAction("com.tmessages.openplayer");
            intent.addCategory("android.intent.category.LAUNCHER");
        } else if (qh7.d5(qh7Var.k) || qh7Var.s4()) {
            intent.setAction("android.intent.action.VIEW");
            TLRPC.Peer peer = qh7Var.k.peer_id;
            boolean z2 = peer instanceof TLRPC.TL_peerUser;
            long j2 = z2 ? peer.user_id : peer instanceof TLRPC.TL_peerChat ? peer.chat_id : peer instanceof TLRPC.TL_peerChannel ? peer.channel_id : 0L;
            if (j2 != 0) {
                if (z2) {
                    StringBuilder o = k09.o(j2, "tg://openmessage?user_id=", "&message_id=");
                    o.append(qh7Var.i1());
                    intent.setData(Uri.parse(o.toString()));
                } else {
                    StringBuilder o2 = k09.o(j2, "tg://openmessage?chat_id=", "&message_id=");
                    o2.append(qh7Var.i1());
                    intent.setData(Uri.parse(o2.toString()));
                }
            }
        }
        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent, b(33554432));
        long P0 = (long) (qh7Var.P0() * 1000.0d);
        if (qh7Var.U3()) {
            String v0 = qh7Var.v0(true);
            String v02 = qh7Var.v0(false);
            if (y20Var3 != null) {
                bitmap2 = y20Var3.p;
                bitmap = y20Var3.o;
            } else {
                bitmap = null;
                bitmap2 = null;
            }
            this.n = null;
            this.f.f0(null);
            if (bitmap2 != null || TextUtils.isEmpty(v0)) {
                mk4.I(yuc.w0);
                this.n = mk4.L(qh7Var.I0()).getAbsolutePath();
            } else {
                boolean z3 = !z;
                Bitmap e = e(v02, true, z3);
                if (e == null) {
                    bitmap = e(v0, false, z3);
                    bitmap2 = bitmap;
                } else {
                    bitmap2 = e(v02, false, z3);
                    bitmap = e;
                }
            }
        } else if (qh7.d5(qh7Var.k) || qh7Var.s4()) {
            long Y1 = qh7Var.Y1();
            boolean B3 = qh7Var.B3();
            int i3 = yuc.w0;
            if (B3) {
                TLRPC.User b2 = cq7.w1(i3).b2(Long.valueOf(Y1));
                if (b2 != null) {
                    C1 = lvc.r(b2);
                    boolean z4 = !z;
                    bitmap = c(b2, true, z4);
                    c = c(b2, false, z4);
                } else {
                    c = null;
                    bitmap = null;
                }
            } else {
                TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-Y1));
                if (O0 != null) {
                    C1 = O0.title;
                    boolean z5 = !z;
                    bitmap = c(O0, true, z5);
                    c = c(O0, false, z5);
                } else {
                    bitmap = null;
                    bitmap2 = null;
                    if (bitmap == null && bitmap2 != null) {
                        bitmap = bitmap2;
                    }
                    A1 = !qh7.d5(qh7Var.k) ? uo6.M0(2131753935, null) : uo6.M0(2131753894, null);
                }
            }
            bitmap2 = c;
            if (bitmap == null) {
                bitmap = bitmap2;
            }
            if (!qh7.d5(qh7Var.k)) {
            }
        } else {
            bitmap = null;
            bitmap2 = bitmap;
        }
        boolean G = MediaController.x().G();
        boolean z6 = !G;
        PendingIntent broadcast = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.previous").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        Context applicationContext = getApplicationContext();
        Intent intent2 = new Intent(this, getClass());
        StringBuilder sb = new StringBuilder();
        Bitmap bitmap4 = bitmap;
        sb.append(getPackageName());
        sb.append(".STOP_PLAYER");
        PendingIntent service = PendingIntent.getService(applicationContext, 0, intent2.setAction(sb.toString()), b(301989888));
        PendingIntent broadcast2 = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent(!G ? "org.telegram.android.musicplayer.pause" : "org.telegram.android.musicplayer.play").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        PendingIntent broadcast3 = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.next").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.seek").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        PendingIntent broadcast4 = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.repeat").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        PendingIntent broadcast5 = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.shuffle").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        Notification.MediaStyle mediaSession = new Notification.MediaStyle().setMediaSession((MediaSession.Token) ((z97) w.b).c.b);
        if (qh7Var.U3()) {
            pendingIntent = broadcast5;
            pendingIntent2 = broadcast3;
            str = "org.telegram.android.musicplayer.shuffle";
            mediaSession.setShowActionsInCompactView(0, 1, 2, 3, 4);
        } else {
            pendingIntent = broadcast5;
            pendingIntent2 = broadcast3;
            str = "org.telegram.android.musicplayer.shuffle";
            if (qh7.d5(qh7Var.k) || qh7Var.s4()) {
                mediaSession.setShowActionsInCompactView(0);
            }
        }
        Notification.Builder builder = new Notification.Builder(this);
        builder.setSmallIcon(R.drawable.player).setOngoing(z6).setContentTitle(C1).setContentText(A1).setSubText((y20Var3 == null || !qh7Var.U3()) ? null : y20Var3.f).setContentIntent(activity).setDeleteIntent(service).setShowWhen(false).setCategory("transport").setPriority(2).setStyle(mediaSession);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            t48.c();
            builder.setChannelId(t48.n0);
        }
        if (bitmap2 != null) {
            builder.setLargeIcon(bitmap2);
        } else {
            builder.setLargeIcon(this.d);
        }
        String M0 = uo6.M0(2131747819, null);
        String M02 = uo6.M0(2131754795, null);
        this.c = new f();
        if (MediaController.x().E0) {
            f fVar = this.c;
            j = 1000;
            fVar.c(1.0f, 6, 0L);
            fVar.e = 0L;
            if (qh7Var.U3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_previous, M02, broadcast).build());
            }
            builder.addAction(new Notification.Action.Builder(R.drawable.loading_animation2, uo6.M0(2131748418, null), (PendingIntent) null).build());
            if (qh7Var.U3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_next, M0, pendingIntent2).build());
            }
            str2 = C1;
            str3 = A1;
            y20Var = y20Var3;
            i = i4;
        } else {
            PendingIntent pendingIntent3 = pendingIntent2;
            j = 1000;
            long j3 = qh7Var.U3() ? 2360118L : 2360070L;
            if (qh7Var.U3()) {
                int i5 = xwa.J0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off;
                i = i4;
                f fVar2 = this.c;
                str2 = C1;
                y20Var = y20Var3;
                String M03 = uo6.M0(2131744878, null);
                if (TextUtils.isEmpty(M03)) {
                    to6.k("You must specify a name to build a CustomAction");
                    return;
                } else {
                    str3 = A1;
                    fVar2.a(new PlaybackStateCompat.CustomAction(str, M03, i5, null));
                }
            } else {
                str2 = C1;
                str3 = A1;
                y20Var = y20Var3;
                i = i4;
            }
            f fVar3 = this.c;
            fVar3.c(d(qh7Var, z6), !G ? 3 : 2, MediaController.x().y0.i0 * 1000);
            fVar3.e = j3;
            if (qh7Var.U3()) {
                int i6 = xwa.O0;
                int i7 = i6 != 1 ? i6 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall;
                f fVar4 = this.c;
                str4 = null;
                String M04 = uo6.M0(2131745835, null);
                if (TextUtils.isEmpty(M04)) {
                    to6.k("You must specify a name to build a CustomAction");
                    return;
                }
                fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M04, i7, null));
            } else {
                str4 = null;
            }
            String M05 = uo6.M0(!G ? 2131754926 : 2131754925, str4);
            if (qh7Var.U3()) {
                builder.addAction(new Notification.Action.Builder(xwa.J0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off, uo6.M0(2131744878, str4), pendingIntent).build());
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_previous, M02, broadcast).build());
            }
            builder.addAction(new Notification.Action.Builder(!G ? R.drawable.ic_action_pause : R.drawable.ic_action_play, M05, broadcast2).build());
            if (qh7Var.U3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_next, M0, pendingIntent3).build());
                int i8 = xwa.O0;
                str5 = null;
                builder.addAction(new Notification.Action.Builder(i8 != 1 ? i8 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall, uo6.M0(2131745835, null), broadcast4).build());
                w.v0(this.c.b());
                g();
                ma7Var = w;
                if (ma7Var != null) {
                    ma7Var.B0(xwa.J0 ? 1 : 0);
                }
                ci3 ci3Var = new ci3((byte) 23);
                String str7 = str3;
                ci3Var.S0("android.media.metadata.ALBUM_ARTIST", str7);
                ci3Var.S0("android.media.metadata.ARTIST", str7);
                ci3Var.R0(P0);
                String str8 = str2;
                ci3Var.S0("android.media.metadata.TITLE", str8);
                if (y20Var == null && qh7Var.U3()) {
                    y20Var2 = y20Var;
                    str6 = y20Var2.f;
                } else {
                    y20Var2 = y20Var;
                    str6 = str5;
                }
                ci3Var.S0("android.media.metadata.ALBUM", str6);
                if (bitmap4 != null || bitmap4.isRecycled()) {
                    bitmap3 = bitmap4;
                } else {
                    bitmap3 = bitmap4;
                    ci3Var.Q0("android.media.metadata.ALBUM_ART", bitmap3);
                }
                w.u0(new MediaMetadataCompat((Bundle) ci3Var.a));
                builder.setVisibility(1);
                Notification build = builder.build();
                if (i < 31) {
                    if (this.h) {
                        ((NotificationManager) getSystemService("notification")).notify(5, build);
                    } else {
                        this.h = true;
                        startForeground(5, build);
                    }
                } else if (G) {
                    stopForeground(false);
                    ((NotificationManager) getSystemService("notification")).notify(5, build);
                } else {
                    startForeground(5, build);
                }
                if (this.a == null) {
                    int i1 = MediaController.x().y0.i1();
                    if (this.e != i1) {
                        this.e = i1;
                        RemoteControlClient.MetadataEditor editMetadata = this.a.editMetadata(true);
                        editMetadata.putString(2, str7);
                        editMetadata.putString(7, str8);
                        if (y20Var2 != null && !TextUtils.isEmpty(y20Var2.f)) {
                            editMetadata.putString(1, y20Var2.f);
                        }
                        editMetadata.putLong(9, MediaController.x().y0.j0 * j);
                        if (bitmap3 != null) {
                            try {
                                editMetadata.putBitmap(100, bitmap3);
                            } catch (Throwable th) {
                                rk4.g(th, true);
                            }
                        }
                        editMetadata.apply();
                        i2 = 2;
                        cn.h3(new vj7(this, (byte) 2), j);
                    } else {
                        i2 = 2;
                    }
                    boolean z7 = MediaController.x().E0;
                    RemoteControlClient remoteControlClient = this.a;
                    if (z7) {
                        remoteControlClient.setPlaybackState(8);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata2 = remoteControlClient.editMetadata(false);
                    editMetadata2.putLong(9, MediaController.x().y0.j0 * 1000);
                    editMetadata2.apply();
                    this.a.setPlaybackState(MediaController.x().G() ? i2 : 3, Math.max(MediaController.x().y0.i0 * 1000, 100L), MediaController.x().G() ? 0.0f : 1.0f);
                    return;
                }
                return;
            }
        }
        str5 = null;
        w.v0(this.c.b());
        g();
        ma7Var = w;
        if (ma7Var != null) {
        }
        ci3 ci3Var2 = new ci3((byte) 23);
        String str72 = str3;
        ci3Var2.S0("android.media.metadata.ALBUM_ARTIST", str72);
        ci3Var2.S0("android.media.metadata.ARTIST", str72);
        ci3Var2.R0(P0);
        String str82 = str2;
        ci3Var2.S0("android.media.metadata.TITLE", str82);
        if (y20Var == null) {
        }
        y20Var2 = y20Var;
        str6 = str5;
        ci3Var2.S0("android.media.metadata.ALBUM", str6);
        if (bitmap4 != null) {
        }
        bitmap3 = bitmap4;
        w.u0(new MediaMetadataCompat((Bundle) ci3Var2.a));
        builder.setVisibility(1);
        Notification build2 = builder.build();
        if (i < 31) {
        }
        if (this.a == null) {
        }
    }

    public final Bitmap c(TLObject tLObject, boolean z, boolean z2) {
        int i = z ? 600 : 100;
        try {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                TLRPC.FileLocation fileLocation = z ? userProfilePhoto.photo_big : userProfilePhoto.photo_small;
                if (fileLocation != null) {
                    mk4.I(yuc.w0);
                    File M = mk4.M(fileLocation, null, true, true);
                    if (M.exists()) {
                        float f = i;
                        return sz5.H(M.getAbsolutePath(), null, f, f, false);
                    }
                    if (z) {
                        if (z2) {
                            this.n = mk4.t(null, fileLocation);
                            this.f.c0(tz5.l(yuc.w0, 0, user), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            } else {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                TLRPC.FileLocation fileLocation2 = z ? chatPhoto.photo_big : chatPhoto.photo_small;
                if (fileLocation2 != null) {
                    mk4.I(yuc.w0);
                    File M2 = mk4.M(fileLocation2, null, true, true);
                    if (M2.exists()) {
                        float f2 = i;
                        return sz5.H(M2.getAbsolutePath(), null, f2, f2, false);
                    }
                    if (z) {
                        if (z2) {
                            this.n = mk4.t(null, fileLocation2);
                            this.f.c0(tz5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            rk4.g(th, true);
        }
        if (z) {
            return null;
        }
        d7c.Q(this);
        le0 le0Var = tLObject instanceof TLRPC.User ? new le0(0, (TLRPC.User) tLObject) : new le0((TLRPC.Chat) tLObject);
        le0Var.r = 1;
        float f3 = i;
        Bitmap createBitmap = Bitmap.createBitmap(cn.M(f3), cn.M(f3), Bitmap.Config.ARGB_8888);
        le0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        le0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        if (i == v28.i2) {
            qh7 qh7Var = MediaController.x().y0;
            if (qh7Var != null) {
                a(qh7Var, false);
                return;
            } else {
                stopSelf();
                return;
            }
        }
        if (i == v28.k2) {
            if (MediaController.x().y0 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * r3.j0) * 1000;
                f(round);
                RemoteControlClient remoteControlClient = this.a;
                if (remoteControlClient != null) {
                    remoteControlClient.setPlaybackState(MediaController.x().G() ? 2 : 3, round, MediaController.x().G() ? 0.0f : 1.0f);
                    return;
                }
                return;
            }
            return;
        }
        if (i == v28.T1) {
            String str3 = (String) objArr[0];
            qh7 qh7Var2 = MediaController.x().y0;
            if (qh7Var2 == null || (str2 = this.n) == null || !str2.equals(str3)) {
                return;
            }
            a(qh7Var2, false);
            return;
        }
        if (i == v28.a2) {
            String str4 = (String) objArr[0];
            qh7 qh7Var3 = MediaController.x().y0;
            if (qh7Var3 == null || (str = this.n) == null || !str.equals(str4)) {
                return;
            }
            a(qh7Var3, false);
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        File w2 = sz5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            float f = z ? 600.0f : 100.0f;
            return sz5.H(absolutePath, null, f, f, false);
        }
        if (!z2) {
            this.n = null;
            return null;
        }
        this.n = w2.getAbsolutePath();
        if (!z) {
            this.f.d0(str, "48_48", null, null, 0L);
        }
        return null;
    }

    public final void f(long j) {
        long j2;
        this.c = new f();
        boolean G = MediaController.x().G();
        boolean z = !G;
        if (MediaController.x().E0) {
            f fVar = this.c;
            fVar.c(1.0f, 6, 0L);
            fVar.e = 0L;
        } else {
            qh7 qh7Var = MediaController.x().y0;
            if (qh7Var == null || !qh7Var.U3()) {
                j2 = 2360070;
            } else {
                int i = xwa.J0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off;
                f fVar2 = this.c;
                String M0 = uo6.M0(2131744878, null);
                if (TextUtils.isEmpty(M0)) {
                    to6.k("You must specify a name to build a CustomAction");
                    return;
                } else {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i, null));
                    j2 = 2360118;
                }
            }
            f fVar3 = this.c;
            fVar3.c(d(qh7Var, z), !G ? 3 : 2, j);
            fVar3.e = j2;
            if (qh7Var != null && qh7Var.U3()) {
                int i2 = xwa.O0;
                int i3 = i2 != 1 ? i2 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall;
                f fVar4 = this.c;
                String M02 = uo6.M0(2131745835, null);
                if (TextUtils.isEmpty(M02)) {
                    to6.k("You must specify a name to build a CustomAction");
                    return;
                }
                fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i3, null));
            }
        }
        w.v0(this.c.b());
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        this.b = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        byte b = 0;
        for (int i = 0; i < 4; i++) {
            v28.f(i).a(this, v28.k2);
            v28.f(i).a(this, v28.i2);
            v28.f(i).a(this, v28.T1);
            v28.f(i).a(this, v28.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.k1 = new gs6(this, (byte) 21);
        if (w == null) {
            w = new ma7(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(cn.M(102.0f), cn.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(R.drawable.nocover_big);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.s0(new yw7(this, b), null);
        w.q0(true);
        g();
        ma7 ma7Var = w;
        if (ma7Var != null) {
            ma7Var.B0(xwa.J0 ? 1 : 0);
        }
        registerReceiver(this.r, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        int i;
        unregisterReceiver(this.r);
        super.onDestroy();
        stopForeground(true);
        RemoteControlClient remoteControlClient = this.a;
        if (remoteControlClient != null) {
            RemoteControlClient.MetadataEditor editMetadata = remoteControlClient.editMetadata(true);
            editMetadata.clear();
            editMetadata.apply();
            this.b.unregisterRemoteControlClient(this.a);
        }
        ma7 ma7Var = w;
        if (ma7Var != null) {
            ma7Var.s0(null, null);
            w.v0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.u0(null);
            i = 0;
            w.q0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            v28.f(i2).n(this, v28.k2);
            v28.f(i2).n(this, v28.i2);
            v28.f(i2).n(this, v28.T1);
            v28.f(i2).n(this, v28.a2);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if ((getPackageName() + ".STOP_PLAYER").equals(intent.getAction())) {
                    MediaController.x().l(true, true, false, false);
                    return 2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null) {
            cn.g3(new r17(this, (byte) 19));
            return 1;
        }
        if (s) {
            ComponentName componentName = new ComponentName(getApplicationContext(), MusicPlayerReceiver.class.getName());
            try {
                if (this.a == null) {
                    this.b.registerMediaButtonEventReceiver(componentName);
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent2.setComponent(componentName);
                    RemoteControlClient remoteControlClient = new RemoteControlClient(PendingIntent.getBroadcast(this, 0, intent2, b(33554432)));
                    this.a = remoteControlClient;
                    this.b.registerRemoteControlClient(remoteControlClient);
                }
                this.a.setTransportControlFlags(v28.S2);
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        a(qh7Var, false);
        return 1;
    }
}
