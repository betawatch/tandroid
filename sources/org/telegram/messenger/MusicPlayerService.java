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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class MusicPlayerService extends Service implements uv7 {
    public static final boolean s;
    public static w37 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final et r = new et(2);

    static {
        s = Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(nm.n1("ro.miui.ui.version.code"));
    }

    public static int b(int i) {
        return (Build.VERSION.SDK_INT >= 31 || !v2i.b()) ? i : i & (-100663297);
    }

    public static float d(xa7 xa7Var, boolean z) {
        if (!z) {
            return 0.0f;
        }
        if (xa7Var == null) {
            return 1.0f;
        }
        if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
            return MediaController.x().t0;
        }
        return 1.0f;
    }

    public static void g() {
        if (w != null) {
            int i = fna.O0;
            w.m0(i != 1 ? i != 2 ? 0 : 1 : 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x055b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(xa7 xa7Var, boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap c;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        String str;
        long j;
        String str2;
        h20 h20Var;
        int i;
        String str3;
        String str4;
        w37 w37Var;
        h20 h20Var2;
        String str5;
        Bitmap bitmap3;
        int i2;
        String D1 = xa7Var.D1(true);
        String B1 = xa7Var.B1(true);
        h20 h20Var3 = MediaController.x().H0;
        Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
        if (xa7Var.V3()) {
            intent.setAction("com.tmessages.openplayer");
            intent.addCategory("android.intent.category.LAUNCHER");
        } else if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
            intent.setAction("android.intent.action.VIEW");
            cic cicVar = xa7Var.k.peer_id;
            boolean z2 = cicVar instanceof tic;
            long j2 = z2 ? cicVar.user_id : cicVar instanceof ric ? cicVar.chat_id : cicVar instanceof pic ? cicVar.channel_id : 0L;
            if (j2 != 0) {
                if (z2) {
                    StringBuilder o = vs8.o(j2, "tg://openmessage?user_id=", "&message_id=");
                    o.append(xa7Var.j1());
                    intent.setData(Uri.parse(o.toString()));
                } else {
                    StringBuilder o2 = vs8.o(j2, "tg://openmessage?chat_id=", "&message_id=");
                    o2.append(xa7Var.j1());
                    intent.setData(Uri.parse(o2.toString()));
                }
            }
        }
        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent, b(33554432));
        long P0 = (long) (xa7Var.P0() * 1000.0d);
        if (xa7Var.V3()) {
            String v0 = xa7Var.v0(true);
            String v02 = xa7Var.v0(false);
            if (h20Var3 != null) {
                bitmap2 = h20Var3.p;
                bitmap = h20Var3.o;
            } else {
                bitmap = null;
                bitmap2 = null;
            }
            this.n = null;
            this.f.e0(null);
            if (bitmap2 != null || TextUtils.isEmpty(v0)) {
                og4.I(b6f.w0);
                this.n = og4.L(xa7Var.I0()).getAbsolutePath();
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
        } else if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
            long Z1 = xa7Var.Z1();
            boolean C3 = xa7Var.C3();
            int i3 = b6f.w0;
            if (C3) {
                qzc b2 = gj7.w1(i3).b2(Long.valueOf(Z1));
                if (b2 != null) {
                    D1 = n6f.r(b2);
                    boolean z4 = !z;
                    bitmap = c(b2, true, z4);
                    c = c(b2, false, z4);
                } else {
                    c = null;
                    bitmap = null;
                }
            } else {
                tub O0 = gj7.w1(i3).O0(Long.valueOf(-Z1));
                if (O0 != null) {
                    D1 = O0.title;
                    boolean z5 = !z;
                    bitmap = c(O0, true, z5);
                    c = c(O0, false, z5);
                } else {
                    bitmap = null;
                    bitmap2 = null;
                    if (bitmap == null && bitmap2 != null) {
                        bitmap = bitmap2;
                    }
                    B1 = !xa7.e5(xa7Var.k) ? ki6.M0(2131753935, null) : ki6.M0(2131753894, null);
                }
            }
            bitmap2 = c;
            if (bitmap == null) {
                bitmap = bitmap2;
            }
            if (!xa7.e5(xa7Var.k)) {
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
        Notification.MediaStyle mediaSession = new Notification.MediaStyle().setMediaSession((MediaSession.Token) ((j37) w.b).c.b);
        if (xa7Var.V3()) {
            pendingIntent = broadcast5;
            pendingIntent2 = broadcast3;
            str = "org.telegram.android.musicplayer.shuffle";
            mediaSession.setShowActionsInCompactView(0, 1, 2, 3, 4);
        } else {
            pendingIntent = broadcast5;
            pendingIntent2 = broadcast3;
            str = "org.telegram.android.musicplayer.shuffle";
            if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
                mediaSession.setShowActionsInCompactView(0);
            }
        }
        Notification.Builder builder = new Notification.Builder(this);
        builder.setSmallIcon(R.drawable.player).setOngoing(z6).setContentTitle(D1).setContentText(B1).setSubText((h20Var3 == null || !xa7Var.V3()) ? null : h20Var3.f).setContentIntent(activity).setDeleteIntent(service).setShowWhen(false).setCategory("transport").setPriority(2).setStyle(mediaSession);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            xx7.c();
            builder.setChannelId(xx7.n0);
        }
        if (bitmap2 != null) {
            builder.setLargeIcon(bitmap2);
        } else {
            builder.setLargeIcon(this.d);
        }
        String M0 = ki6.M0(2131747819, null);
        String M02 = ki6.M0(2131754795, null);
        this.c = new f();
        if (MediaController.x().E0) {
            f fVar = this.c;
            j = 1000;
            fVar.c(1.0f, 6, 0L);
            fVar.e = 0L;
            if (xa7Var.V3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_previous, M02, broadcast).build());
            }
            builder.addAction(new Notification.Action.Builder(R.drawable.loading_animation2, ki6.M0(2131748418, null), (PendingIntent) null).build());
            if (xa7Var.V3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_next, M0, pendingIntent2).build());
            }
            str2 = D1;
            h20Var = h20Var3;
            i = i4;
        } else {
            PendingIntent pendingIntent3 = pendingIntent2;
            j = 1000;
            long j3 = xa7Var.V3() ? 2360118L : 2360070L;
            if (xa7Var.V3()) {
                int i5 = fna.J0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off;
                f fVar2 = this.c;
                h20Var = h20Var3;
                i = i4;
                String M03 = ki6.M0(2131744878, null);
                if (TextUtils.isEmpty(M03)) {
                    ji6.l("You must specify a name to build a CustomAction");
                    return;
                } else {
                    str2 = D1;
                    fVar2.a(new PlaybackStateCompat.CustomAction(str, M03, i5, null));
                }
            } else {
                str2 = D1;
                h20Var = h20Var3;
                i = i4;
            }
            f fVar3 = this.c;
            fVar3.c(d(xa7Var, z6), !G ? 3 : 2, MediaController.x().y0.i0 * 1000);
            fVar3.e = j3;
            if (xa7Var.V3()) {
                int i6 = fna.O0;
                int i7 = i6 != 1 ? i6 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall;
                f fVar4 = this.c;
                str3 = null;
                String M04 = ki6.M0(2131745835, null);
                if (TextUtils.isEmpty(M04)) {
                    ji6.l("You must specify a name to build a CustomAction");
                    return;
                }
                fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M04, i7, null));
            } else {
                str3 = null;
            }
            String M05 = ki6.M0(!G ? 2131754926 : 2131754925, str3);
            if (xa7Var.V3()) {
                builder.addAction(new Notification.Action.Builder(fna.J0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off, ki6.M0(2131744878, str3), pendingIntent).build());
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_previous, M02, broadcast).build());
            }
            builder.addAction(new Notification.Action.Builder(!G ? R.drawable.ic_action_pause : R.drawable.ic_action_play, M05, broadcast2).build());
            if (xa7Var.V3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_next, M0, pendingIntent3).build());
                int i8 = fna.O0;
                str4 = null;
                builder.addAction(new Notification.Action.Builder(i8 != 1 ? i8 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall, ki6.M0(2131745835, null), broadcast4).build());
                w.k0(this.c.b());
                g();
                w37Var = w;
                if (w37Var != null) {
                    w37Var.o0(fna.J0 ? 1 : 0);
                }
                wz6 wz6Var = new wz6();
                wz6Var.j("android.media.metadata.ALBUM_ARTIST", B1);
                wz6Var.j("android.media.metadata.ARTIST", B1);
                wz6Var.i(P0);
                String str6 = str2;
                wz6Var.j("android.media.metadata.TITLE", str6);
                if (h20Var == null && xa7Var.V3()) {
                    h20Var2 = h20Var;
                    str5 = h20Var2.f;
                } else {
                    h20Var2 = h20Var;
                    str5 = str4;
                }
                wz6Var.j("android.media.metadata.ALBUM", str5);
                if (bitmap4 != null || bitmap4.isRecycled()) {
                    bitmap3 = bitmap4;
                } else {
                    bitmap3 = bitmap4;
                    wz6Var.h("android.media.metadata.ALBUM_ART", bitmap3);
                }
                w.j0(new MediaMetadataCompat(wz6Var.a));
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
                    int j1 = MediaController.x().y0.j1();
                    if (this.e != j1) {
                        this.e = j1;
                        RemoteControlClient.MetadataEditor editMetadata = this.a.editMetadata(true);
                        i2 = 2;
                        editMetadata.putString(2, B1);
                        editMetadata.putString(7, str6);
                        if (h20Var2 != null && !TextUtils.isEmpty(h20Var2.f)) {
                            editMetadata.putString(1, h20Var2.f);
                        }
                        editMetadata.putLong(9, MediaController.x().y0.j0 * j);
                        if (bitmap3 != null) {
                            try {
                                editMetadata.putBitmap(100, bitmap3);
                            } catch (Throwable th) {
                                tg4.g(th, true);
                            }
                        }
                        editMetadata.apply();
                        nm.i3(new bv6(this, (byte) 6), j);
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
        str4 = null;
        w.k0(this.c.b());
        g();
        w37Var = w;
        if (w37Var != null) {
        }
        wz6 wz6Var2 = new wz6();
        wz6Var2.j("android.media.metadata.ALBUM_ARTIST", B1);
        wz6Var2.j("android.media.metadata.ARTIST", B1);
        wz6Var2.i(P0);
        String str62 = str2;
        wz6Var2.j("android.media.metadata.TITLE", str62);
        if (h20Var == null) {
        }
        h20Var2 = h20Var;
        str5 = str4;
        wz6Var2.j("android.media.metadata.ALBUM", str5);
        if (bitmap4 != null) {
        }
        bitmap3 = bitmap4;
        w.j0(new MediaMetadataCompat(wz6Var2.a));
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
            if (tLObject instanceof qzc) {
                qzc qzcVar = (qzc) tLObject;
                TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                TLRPC.FileLocation fileLocation = z ? userProfilePhoto.photo_big : userProfilePhoto.photo_small;
                if (fileLocation != null) {
                    og4.I(b6f.w0);
                    File M = og4.M(fileLocation, null, true, true);
                    if (M.exists()) {
                        float f = i;
                        return xt5.H(M.getAbsolutePath(), null, f, f, false);
                    }
                    if (z) {
                        if (z2) {
                            this.n = og4.t(null, fileLocation);
                            this.f.b0(yt5.l(b6f.w0, 0, qzcVar), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            } else {
                tub tubVar = (tub) tLObject;
                TLRPC.ChatPhoto chatPhoto = tubVar.photo;
                TLRPC.FileLocation fileLocation2 = z ? chatPhoto.photo_big : chatPhoto.photo_small;
                if (fileLocation2 != null) {
                    og4.I(b6f.w0);
                    File M2 = og4.M(fileLocation2, null, true, true);
                    if (M2.exists()) {
                        float f2 = i;
                        return xt5.H(M2.getAbsolutePath(), null, f2, f2, false);
                    }
                    if (z) {
                        if (z2) {
                            this.n = og4.t(null, fileLocation2);
                            this.f.b0(yt5.a(0, tubVar), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        if (z) {
            return null;
        }
        aje.Q(this);
        sd0 sd0Var = tLObject instanceof qzc ? new sd0(0, (qzc) tLObject) : new sd0((tub) tLObject);
        sd0Var.r = 1;
        float f3 = i;
        Bitmap createBitmap = Bitmap.createBitmap(nm.M(f3), nm.M(f3), Bitmap.Config.ARGB_8888);
        sd0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        sd0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        if (i == yv7.i2) {
            xa7 xa7Var = MediaController.x().y0;
            if (xa7Var != null) {
                a(xa7Var, false);
                return;
            } else {
                stopSelf();
                return;
            }
        }
        if (i == yv7.k2) {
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
        if (i == yv7.T1) {
            String str3 = (String) objArr[0];
            xa7 xa7Var2 = MediaController.x().y0;
            if (xa7Var2 == null || (str2 = this.n) == null || !str2.equals(str3)) {
                return;
            }
            a(xa7Var2, false);
            return;
        }
        if (i == yv7.a2) {
            String str4 = (String) objArr[0];
            xa7 xa7Var3 = MediaController.x().y0;
            if (xa7Var3 == null || (str = this.n) == null || !str.equals(str4)) {
                return;
            }
            a(xa7Var3, false);
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        File w2 = xt5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            float f = z ? 600.0f : 100.0f;
            return xt5.H(absolutePath, null, f, f, false);
        }
        if (!z2) {
            this.n = null;
            return null;
        }
        this.n = w2.getAbsolutePath();
        if (!z) {
            this.f.c0(str, "48_48", null, null, 0L);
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
            xa7 xa7Var = MediaController.x().y0;
            if (xa7Var == null || !xa7Var.V3()) {
                j2 = 2360070;
            } else {
                int i = fna.J0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off;
                f fVar2 = this.c;
                String M0 = ki6.M0(2131744878, null);
                if (TextUtils.isEmpty(M0)) {
                    ji6.l("You must specify a name to build a CustomAction");
                    return;
                } else {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i, null));
                    j2 = 2360118;
                }
            }
            f fVar3 = this.c;
            fVar3.c(d(xa7Var, z), !G ? 3 : 2, j);
            fVar3.e = j2;
            if (xa7Var != null && xa7Var.V3()) {
                int i2 = fna.O0;
                int i3 = i2 != 1 ? i2 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall;
                f fVar4 = this.c;
                String M02 = ki6.M0(2131745835, null);
                if (TextUtils.isEmpty(M02)) {
                    ji6.l("You must specify a name to build a CustomAction");
                    return;
                }
                fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i3, null));
            }
        }
        w.k0(this.c.b());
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
            yv7.f(i).a(this, yv7.k2);
            yv7.f(i).a(this, yv7.i2);
            yv7.f(i).a(this, yv7.T1);
            yv7.f(i).a(this, yv7.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.k1 = new vl6(this, (byte) 21);
        if (w == null) {
            w = new w37(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(nm.M(102.0f), nm.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(R.drawable.nocover_big);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.h0(new eq7(this, b), null);
        w.f0(true);
        g();
        w37 w37Var = w;
        if (w37Var != null) {
            w37Var.o0(fna.J0 ? 1 : 0);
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
        w37 w37Var = w;
        if (w37Var != null) {
            w37Var.h0(null, null);
            w.k0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.j0(null);
            i = 0;
            w.f0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            yv7.f(i2).n(this, yv7.k2);
            yv7.f(i2).n(this, yv7.i2);
            yv7.f(i2).n(this, yv7.T1);
            yv7.f(i2).n(this, yv7.a2);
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
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var == null) {
            nm.h3(new av6(this, (byte) 19));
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
                this.a.setTransportControlFlags(yv7.S2);
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
        a(xa7Var, false);
        return 1;
    }
}
