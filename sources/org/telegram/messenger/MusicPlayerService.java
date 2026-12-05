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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class MusicPlayerService extends Service implements nt7 {
    public static final boolean s;
    public static z17 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final gs r = new gs(2);

    static {
        s = Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(pl.l1("ro.miui.ui.version.code"));
    }

    public static int b(int i) {
        return (Build.VERSION.SDK_INT >= 31 || !vbf.b()) ? i : i & (-100663297);
    }

    public static float d(e97 e97Var, boolean z) {
        if (!z) {
            return 0.0f;
        }
        if (e97Var == null) {
            return 1.0f;
        }
        if (e97.R4(e97Var.k) || e97Var.h4()) {
            return MediaController.z().q0;
        }
        return 1.0f;
    }

    public static void g() {
        if (w != null) {
            int i = tla.N0;
            w.w0(i != 1 ? i != 2 ? 0 : 1 : 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0558  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(e97 e97Var, boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap c;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        String str;
        long j;
        String str2;
        String str3;
        f10 f10Var;
        int i;
        String str4;
        String str5;
        z17 z17Var;
        f10 f10Var2;
        Bitmap bitmap3;
        int i2;
        int i3;
        String z1 = e97Var.z1(true);
        String x1 = e97Var.x1(true);
        f10 f10Var3 = MediaController.z().E0;
        Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
        if (e97Var.J3()) {
            intent.setAction("com.tmessages.openplayer");
            intent.addCategory("android.intent.category.LAUNCHER");
        } else if (e97.R4(e97Var.k) || e97Var.h4()) {
            intent.setAction("android.intent.action.VIEW");
            TLRPC.Peer peer = e97Var.k.peer_id;
            boolean z2 = peer instanceof TLRPC.TL_peerUser;
            long j2 = z2 ? peer.user_id : peer instanceof TLRPC.TL_peerChat ? peer.chat_id : peer instanceof TLRPC.TL_peerChannel ? peer.channel_id : 0L;
            if (j2 != 0) {
                if (z2) {
                    StringBuilder o = xq8.o(j2, "tg://openmessage?user_id=", "&message_id=");
                    o.append(e97Var.f1());
                    intent.setData(Uri.parse(o.toString()));
                } else {
                    StringBuilder o2 = xq8.o(j2, "tg://openmessage?chat_id=", "&message_id=");
                    o2.append(e97Var.f1());
                    intent.setData(Uri.parse(o2.toString()));
                }
            }
        }
        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent, b(33554432));
        long M0 = (long) (e97Var.M0() * 1000.0d);
        if (e97Var.J3()) {
            String u0 = e97Var.u0(true);
            String u02 = e97Var.u0(false);
            if (f10Var3 != null) {
                bitmap2 = f10Var3.p;
                bitmap = f10Var3.o;
            } else {
                bitmap = null;
                bitmap2 = null;
            }
            this.n = null;
            this.f.g0(null);
            if (bitmap2 != null || TextUtils.isEmpty(u0)) {
                ze4.H(nic.t0);
                this.n = ze4.K(e97Var.F0()).getAbsolutePath();
            } else {
                boolean z3 = !z;
                Bitmap e = e(u02, true, z3);
                if (e == null) {
                    bitmap = e(u0, false, z3);
                    bitmap2 = bitmap;
                } else {
                    bitmap2 = e(u02, false, z3);
                    bitmap = e;
                }
            }
        } else if (e97.R4(e97Var.k) || e97Var.h4()) {
            long S1 = e97Var.S1();
            boolean q3 = e97Var.q3();
            int i4 = nic.t0;
            if (q3) {
                TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(S1));
                if (X1 != null) {
                    z1 = bjc.r(X1);
                    boolean z4 = !z;
                    bitmap = c(X1, true, z4);
                    c = c(X1, false, z4);
                } else {
                    c = null;
                    bitmap = null;
                }
            } else {
                TLRPC.Chat M02 = kh7.s1(i4).M0(Long.valueOf(-S1));
                if (M02 != null) {
                    z1 = M02.title;
                    boolean z5 = !z;
                    bitmap = c(M02, true, z5);
                    c = c(M02, false, z5);
                } else {
                    bitmap = null;
                    bitmap2 = null;
                    if (bitmap == null && bitmap2 != null) {
                        bitmap = bitmap2;
                    }
                    x1 = !e97.R4(e97Var.k) ? ag6.M0(2131753967, null) : ag6.M0(2131753926, null);
                }
            }
            bitmap2 = c;
            if (bitmap == null) {
                bitmap = bitmap2;
            }
            if (!e97.R4(e97Var.k)) {
            }
        } else {
            bitmap = null;
            bitmap2 = bitmap;
        }
        boolean G = MediaController.z().G();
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
        Notification.MediaStyle mediaSession = new Notification.MediaStyle().setMediaSession((MediaSession.Token) ((m17) w.b).c.b);
        if (e97Var.J3()) {
            pendingIntent = broadcast5;
            pendingIntent2 = broadcast3;
            str = "org.telegram.android.musicplayer.shuffle";
            mediaSession.setShowActionsInCompactView(0, 1, 2, 3, 4);
        } else {
            pendingIntent = broadcast5;
            pendingIntent2 = broadcast3;
            str = "org.telegram.android.musicplayer.shuffle";
            if (e97.R4(e97Var.k) || e97Var.h4()) {
                mediaSession.setShowActionsInCompactView(0);
            }
        }
        Notification.Builder builder = new Notification.Builder(this);
        builder.setSmallIcon(R.drawable.player).setOngoing(z6).setContentTitle(z1).setContentText(x1).setSubText((f10Var3 == null || !e97Var.J3()) ? null : f10Var3.f).setContentIntent(activity).setDeleteIntent(service).setShowWhen(false).setCategory("transport").setPriority(2).setStyle(mediaSession);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            qv7.c();
            builder.setChannelId(qv7.k0);
        }
        if (bitmap2 != null) {
            builder.setLargeIcon(bitmap2);
        } else {
            builder.setLargeIcon(this.d);
        }
        String M03 = ag6.M0(2131747928, null);
        String M04 = ag6.M0(2131754795, null);
        this.c = new f();
        if (MediaController.z().B0) {
            f fVar = this.c;
            j = 1000;
            fVar.c(6, 0L, 1.0f);
            fVar.e = 0L;
            if (e97Var.J3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_previous, M04, broadcast).build());
            }
            builder.addAction(new Notification.Action.Builder(R.drawable.loading_animation2, ag6.M0(2131748522, null), (PendingIntent) null).build());
            if (e97Var.J3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_next, M03, pendingIntent2).build());
            }
            str2 = z1;
            str3 = x1;
            f10Var = f10Var3;
            i = i5;
        } else {
            PendingIntent pendingIntent3 = pendingIntent2;
            j = 1000;
            long j3 = e97Var.J3() ? 2360118L : 2360070L;
            if (e97Var.J3()) {
                int i6 = tla.I0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off;
                i = i5;
                f fVar2 = this.c;
                str2 = z1;
                f10Var = f10Var3;
                String M05 = ag6.M0(2131744994, null);
                if (TextUtils.isEmpty(M05)) {
                    zf6.i("You must specify a name to build a CustomAction");
                    return;
                } else {
                    str3 = x1;
                    fVar2.a(new PlaybackStateCompat.CustomAction(str, M05, i6, null));
                }
            } else {
                str2 = z1;
                str3 = x1;
                f10Var = f10Var3;
                i = i5;
            }
            f fVar3 = this.c;
            fVar3.c(!G ? 3 : 2, MediaController.z().v0.i0 * 1000, d(e97Var, z6));
            fVar3.e = j3;
            if (e97Var.J3()) {
                int i7 = tla.N0;
                int i8 = i7 != 1 ? i7 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall;
                f fVar4 = this.c;
                str4 = null;
                String M06 = ag6.M0(2131745945, null);
                if (TextUtils.isEmpty(M06)) {
                    zf6.i("You must specify a name to build a CustomAction");
                    return;
                }
                fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M06, i8, null));
            } else {
                str4 = null;
            }
            String M07 = ag6.M0(!G ? 2131754926 : 2131754925, str4);
            if (e97Var.J3()) {
                builder.addAction(new Notification.Action.Builder(tla.I0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off, ag6.M0(2131744994, str4), pendingIntent).build());
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_previous, M04, broadcast).build());
            }
            builder.addAction(new Notification.Action.Builder(!G ? R.drawable.ic_action_pause : R.drawable.ic_action_play, M07, broadcast2).build());
            if (e97Var.J3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_next, M03, pendingIntent3).build());
                int i9 = tla.N0;
                str5 = null;
                builder.addAction(new Notification.Action.Builder(i9 != 1 ? i9 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall, ag6.M0(2131745945, null), broadcast4).build());
                w.t0(this.c.b());
                g();
                z17Var = w;
                if (z17Var != null) {
                    z17Var.x0(tla.I0 ? 1 : 0);
                }
                xx6 xx6Var = new xx6();
                String str6 = str3;
                xx6Var.j("android.media.metadata.ALBUM_ARTIST", str6);
                xx6Var.j("android.media.metadata.ARTIST", str6);
                xx6Var.i(M0);
                String str7 = str2;
                xx6Var.j("android.media.metadata.TITLE", str7);
                if (f10Var == null && e97Var.J3()) {
                    f10Var2 = f10Var;
                    str5 = f10Var2.f;
                } else {
                    f10Var2 = f10Var;
                }
                xx6Var.j("android.media.metadata.ALBUM", str5);
                if (bitmap4 != null || bitmap4.isRecycled()) {
                    bitmap3 = bitmap4;
                } else {
                    bitmap3 = bitmap4;
                    xx6Var.h("android.media.metadata.ALBUM_ART", bitmap3);
                }
                w.s0(new MediaMetadataCompat(xx6Var.a));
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
                    int f1 = MediaController.z().v0.f1();
                    if (this.e != f1) {
                        this.e = f1;
                        RemoteControlClient.MetadataEditor editMetadata = this.a.editMetadata(true);
                        i2 = 2;
                        editMetadata.putString(2, str6);
                        editMetadata.putString(7, str7);
                        if (f10Var2 != null && !TextUtils.isEmpty(f10Var2.f)) {
                            editMetadata.putString(1, f10Var2.f);
                        }
                        editMetadata.putLong(9, MediaController.z().v0.j0 * j);
                        if (bitmap3 != null) {
                            try {
                                editMetadata.putBitmap(100, bitmap3);
                            } catch (Throwable th) {
                                ef4.g(th, true);
                            }
                        }
                        editMetadata.apply();
                        i3 = 3;
                        pl.f3(new k97(this, (byte) 3), j);
                    } else {
                        i2 = 2;
                        i3 = 3;
                    }
                    boolean z7 = MediaController.z().B0;
                    RemoteControlClient remoteControlClient = this.a;
                    if (z7) {
                        remoteControlClient.setPlaybackState(8);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata2 = remoteControlClient.editMetadata(false);
                    editMetadata2.putLong(9, MediaController.z().v0.j0 * 1000);
                    editMetadata2.apply();
                    this.a.setPlaybackState(MediaController.z().G() ? i2 : i3, Math.max(MediaController.z().v0.i0 * 1000, 100L), MediaController.z().G() ? 0.0f : 1.0f);
                    return;
                }
                return;
            }
        }
        str5 = null;
        w.t0(this.c.b());
        g();
        z17Var = w;
        if (z17Var != null) {
        }
        xx6 xx6Var2 = new xx6();
        String str62 = str3;
        xx6Var2.j("android.media.metadata.ALBUM_ARTIST", str62);
        xx6Var2.j("android.media.metadata.ARTIST", str62);
        xx6Var2.i(M0);
        String str72 = str2;
        xx6Var2.j("android.media.metadata.TITLE", str72);
        if (f10Var == null) {
        }
        f10Var2 = f10Var;
        xx6Var2.j("android.media.metadata.ALBUM", str5);
        if (bitmap4 != null) {
        }
        bitmap3 = bitmap4;
        w.s0(new MediaMetadataCompat(xx6Var2.a));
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
                    ze4.H(nic.t0);
                    File L = ze4.L(fileLocation, null, true, true);
                    if (L.exists()) {
                        float f = i;
                        return kr5.H(L.getAbsolutePath(), null, f, f, false);
                    }
                    if (z) {
                        if (z2) {
                            this.n = ze4.s(null, fileLocation);
                            this.f.d0(lr5.l(nic.t0, 0, user), "", null, null, null, 0);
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
                    ze4.H(nic.t0);
                    File L2 = ze4.L(fileLocation2, null, true, true);
                    if (L2.exists()) {
                        float f2 = i;
                        return kr5.H(L2.getAbsolutePath(), null, f2, f2, false);
                    }
                    if (z) {
                        if (z2) {
                            this.n = ze4.s(null, fileLocation2);
                            this.f.d0(lr5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ef4.g(th, true);
        }
        if (z) {
            return null;
        }
        lvb.S(this);
        pc0 pc0Var = tLObject instanceof TLRPC.User ? new pc0(0, (TLRPC.User) tLObject) : new pc0((TLRPC.Chat) tLObject);
        pc0Var.r = 1;
        float f3 = i;
        Bitmap createBitmap = Bitmap.createBitmap(pl.M(f3), pl.M(f3), Bitmap.Config.ARGB_8888);
        pc0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        pc0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        if (i == rt7.i2) {
            e97 e97Var = MediaController.z().v0;
            if (e97Var != null) {
                a(e97Var, false);
                return;
            } else {
                stopSelf();
                return;
            }
        }
        if (i == rt7.k2) {
            if (MediaController.z().v0 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * r3.j0) * 1000;
                f(round);
                RemoteControlClient remoteControlClient = this.a;
                if (remoteControlClient != null) {
                    remoteControlClient.setPlaybackState(MediaController.z().G() ? 2 : 3, round, MediaController.z().G() ? 0.0f : 1.0f);
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.T1) {
            String str3 = (String) objArr[0];
            e97 e97Var2 = MediaController.z().v0;
            if (e97Var2 == null || (str2 = this.n) == null || !str2.equals(str3)) {
                return;
            }
            a(e97Var2, false);
            return;
        }
        if (i == rt7.a2) {
            String str4 = (String) objArr[0];
            e97 e97Var3 = MediaController.z().v0;
            if (e97Var3 == null || (str = this.n) == null || !str.equals(str4)) {
                return;
            }
            a(e97Var3, false);
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        File w2 = kr5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            float f = z ? 600.0f : 100.0f;
            return kr5.H(absolutePath, null, f, f, false);
        }
        if (!z2) {
            this.n = null;
            return null;
        }
        this.n = w2.getAbsolutePath();
        if (!z) {
            this.f.e0(str, "48_48", null, null, 0L);
        }
        return null;
    }

    public final void f(long j) {
        long j2;
        this.c = new f();
        boolean G = MediaController.z().G();
        boolean z = !G;
        if (MediaController.z().B0) {
            f fVar = this.c;
            fVar.c(6, 0L, 1.0f);
            fVar.e = 0L;
        } else {
            e97 e97Var = MediaController.z().v0;
            if (e97Var == null || !e97Var.J3()) {
                j2 = 2360070;
            } else {
                int i = tla.I0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off;
                f fVar2 = this.c;
                String M0 = ag6.M0(2131744994, null);
                if (TextUtils.isEmpty(M0)) {
                    zf6.i("You must specify a name to build a CustomAction");
                    return;
                } else {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i, null));
                    j2 = 2360118;
                }
            }
            f fVar3 = this.c;
            fVar3.c(!G ? 3 : 2, j, d(e97Var, z));
            fVar3.e = j2;
            if (e97Var != null && e97Var.J3()) {
                int i2 = tla.N0;
                int i3 = i2 != 1 ? i2 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall;
                f fVar4 = this.c;
                String M02 = ag6.M0(2131745945, null);
                if (TextUtils.isEmpty(M02)) {
                    zf6.i("You must specify a name to build a CustomAction");
                    return;
                }
                fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i3, null));
            }
        }
        w.t0(this.c.b());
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
            rt7.f(i).a(this, rt7.k2);
            rt7.f(i).a(this, rt7.i2);
            rt7.f(i).a(this, rt7.T1);
            rt7.f(i).a(this, rt7.a2);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.h1 = new mq6(this, (byte) 17);
        if (w == null) {
            w = new z17(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(pl.M(102.0f), pl.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(R.drawable.nocover_big);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.q0(new ao7(this, b), null);
        w.n0(true);
        g();
        z17 z17Var = w;
        if (z17Var != null) {
            z17Var.x0(tla.I0 ? 1 : 0);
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
        z17 z17Var = w;
        if (z17Var != null) {
            z17Var.q0(null, null);
            w.t0(new PlaybackStateCompat(1, 0L, 0L, 0.0f, 0L, 0, null, SystemClock.elapsedRealtime(), new ArrayList(), -1L, null));
            w.s0(null);
            i = 0;
            w.n0(false);
        } else {
            i = 0;
        }
        for (int i2 = i; i2 < 4; i2++) {
            rt7.f(i2).n(this, rt7.k2);
            rt7.f(i2).n(this, rt7.i2);
            rt7.f(i2).n(this, rt7.T1);
            rt7.f(i2).n(this, rt7.a2);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if ((getPackageName() + ".STOP_PLAYER").equals(intent.getAction())) {
                    MediaController.z().m(true, true, false, false);
                    return 2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null) {
            pl.e3(new ob7(this, (byte) 6));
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
                this.a.setTransportControlFlags(rt7.S2);
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
        }
        a(e97Var, false);
        return 1;
    }
}
