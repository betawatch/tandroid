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
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class MusicPlayerService extends Service implements zr7 {
    public static final boolean s;
    public static n17 w;
    public RemoteControlClient a;
    public AudioManager b;
    public f c;
    public Bitmap d;
    public int e;
    public ImageReceiver f;
    public boolean h;
    public String n;
    public final fs r = new fs(2);

    static {
        s = Build.VERSION.SDK_INT < 29 && !TextUtils.isEmpty(ol.k1("ro.miui.ui.version.code"));
    }

    public static int b(int i) {
        return (Build.VERSION.SDK_INT >= 31 || !caf.b()) ? i : i & (-100663297);
    }

    public static float d(s87 s87Var, boolean z) {
        if (!z) {
            return 0.0f;
        }
        if (s87Var == null) {
            return 1.0f;
        }
        if (s87.Q4(s87Var.k) || s87Var.g4()) {
            return MediaController.y().q0;
        }
        return 1.0f;
    }

    public static void g() {
        if (w != null) {
            int i = lka.N0;
            w.w0(i != 1 ? i != 2 ? 0 : 1 : 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x055c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(s87 s87Var, boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap c;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        String str;
        long j;
        String str2;
        String str3;
        e10 e10Var;
        int i;
        String str4;
        String str5;
        n17 n17Var;
        e10 e10Var2;
        Bitmap bitmap3;
        int i2;
        int i3;
        String y1 = s87Var.y1(true);
        String w1 = s87Var.w1(true);
        e10 e10Var3 = MediaController.y().E0;
        Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
        if (s87Var.I3()) {
            intent.setAction("com.tmessages.openplayer");
            intent.addCategory("android.intent.category.LAUNCHER");
        } else if (s87.Q4(s87Var.k) || s87Var.g4()) {
            intent.setAction("android.intent.action.VIEW");
            TLRPC.Peer peer = s87Var.k.peer_id;
            boolean z2 = peer instanceof TLRPC.TL_peerUser;
            long j2 = z2 ? peer.user_id : peer instanceof TLRPC.TL_peerChat ? peer.chat_id : peer instanceof TLRPC.TL_peerChannel ? peer.channel_id : 0L;
            if (j2 != 0) {
                if (z2) {
                    StringBuilder o = np8.o(j2, "tg://openmessage?user_id=", "&message_id=");
                    o.append(s87Var.e1());
                    intent.setData(Uri.parse(o.toString()));
                } else {
                    StringBuilder o2 = np8.o(j2, "tg://openmessage?chat_id=", "&message_id=");
                    o2.append(s87Var.e1());
                    intent.setData(Uri.parse(o2.toString()));
                }
            }
        }
        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent, b(33554432));
        long L0 = (long) (s87Var.L0() * 1000.0d);
        if (s87Var.I3()) {
            String u0 = s87Var.u0(true);
            String u02 = s87Var.u0(false);
            if (e10Var3 != null) {
                bitmap2 = e10Var3.p;
                bitmap = e10Var3.o;
            } else {
                bitmap = null;
                bitmap2 = null;
            }
            this.n = null;
            this.f.g0(null);
            if (bitmap2 != null || TextUtils.isEmpty(u0)) {
                pe4.H(xgc.t0);
                this.n = pe4.J(s87Var.F0()).getAbsolutePath();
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
        } else if (s87.Q4(s87Var.k) || s87Var.g4()) {
            long R1 = s87Var.R1();
            boolean p3 = s87Var.p3();
            int i4 = xgc.t0;
            if (p3) {
                TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(R1));
                if (X1 != null) {
                    y1 = lhc.r(X1);
                    boolean z4 = !z;
                    bitmap = c(X1, true, z4);
                    c = c(X1, false, z4);
                } else {
                    c = null;
                    bitmap = null;
                }
            } else {
                TLRPC.Chat M0 = yg7.s1(i4).M0(Long.valueOf(-R1));
                if (M0 != null) {
                    y1 = M0.title;
                    boolean z5 = !z;
                    bitmap = c(M0, true, z5);
                    c = c(M0, false, z5);
                } else {
                    bitmap = null;
                    bitmap2 = null;
                    if (bitmap == null && bitmap2 != null) {
                        bitmap = bitmap2;
                    }
                    w1 = !s87.Q4(s87Var.k) ? of6.M0(2131753967, null) : of6.M0(2131753926, null);
                }
            }
            bitmap2 = c;
            if (bitmap == null) {
                bitmap = bitmap2;
            }
            if (!s87.Q4(s87Var.k)) {
            }
        } else {
            bitmap = null;
            bitmap2 = bitmap;
        }
        boolean F = MediaController.y().F();
        boolean z6 = !F;
        PendingIntent broadcast = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.previous").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        Context applicationContext = getApplicationContext();
        Intent intent2 = new Intent(this, getClass());
        StringBuilder sb = new StringBuilder();
        Bitmap bitmap4 = bitmap;
        sb.append(getPackageName());
        sb.append(".STOP_PLAYER");
        PendingIntent service = PendingIntent.getService(applicationContext, 0, intent2.setAction(sb.toString()), b(301989888));
        PendingIntent broadcast2 = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent(!F ? "org.telegram.android.musicplayer.pause" : "org.telegram.android.musicplayer.play").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        PendingIntent broadcast3 = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.next").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.seek").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        PendingIntent broadcast4 = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.repeat").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        PendingIntent broadcast5 = PendingIntent.getBroadcast(getApplicationContext(), 0, new Intent("org.telegram.android.musicplayer.shuffle").setComponent(new ComponentName(this, (Class<?>) MusicPlayerReceiver.class)), b(301989888));
        Notification.MediaStyle mediaSession = new Notification.MediaStyle().setMediaSession((MediaSession.Token) ((a17) w.b).c.b);
        if (s87Var.I3()) {
            pendingIntent = broadcast5;
            pendingIntent2 = broadcast3;
            str = "org.telegram.android.musicplayer.shuffle";
            mediaSession.setShowActionsInCompactView(0, 1, 2, 3, 4);
        } else {
            pendingIntent = broadcast5;
            pendingIntent2 = broadcast3;
            str = "org.telegram.android.musicplayer.shuffle";
            if (s87.Q4(s87Var.k) || s87Var.g4()) {
                mediaSession.setShowActionsInCompactView(0);
            }
        }
        Notification.Builder builder = new Notification.Builder(this);
        builder.setSmallIcon(R.drawable.player).setOngoing(z6).setContentTitle(y1).setContentText(w1).setSubText((e10Var3 == null || !s87Var.I3()) ? null : e10Var3.f).setContentIntent(activity).setDeleteIntent(service).setShowWhen(false).setCategory("transport").setPriority(2).setStyle(mediaSession);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            eu7.c();
            builder.setChannelId(eu7.k0);
        }
        if (bitmap2 != null) {
            builder.setLargeIcon(bitmap2);
        } else {
            builder.setLargeIcon(this.d);
        }
        String M02 = of6.M0(2131747968, null);
        String M03 = of6.M0(2131754795, null);
        this.c = new f();
        if (MediaController.y().B0) {
            f fVar = this.c;
            j = 1000;
            fVar.c(6, 0L, 1.0f);
            fVar.e = 0L;
            if (s87Var.I3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_previous, M03, broadcast).build());
            }
            builder.addAction(new Notification.Action.Builder(R.drawable.loading_animation2, of6.M0(2131748522, null), (PendingIntent) null).build());
            if (s87Var.I3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_next, M02, pendingIntent2).build());
            }
            str2 = y1;
            str3 = w1;
            e10Var = e10Var3;
            i = i5;
        } else {
            PendingIntent pendingIntent3 = pendingIntent2;
            j = 1000;
            long j3 = s87Var.I3() ? 2360118L : 2360070L;
            if (s87Var.I3()) {
                int i6 = lka.I0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off;
                i = i5;
                f fVar2 = this.c;
                str2 = y1;
                e10Var = e10Var3;
                String M04 = of6.M0(2131745037, null);
                if (TextUtils.isEmpty(M04)) {
                    nf6.i("You must specify a name to build a CustomAction");
                    return;
                } else {
                    str3 = w1;
                    fVar2.a(new PlaybackStateCompat.CustomAction(str, M04, i6, null));
                }
            } else {
                str2 = y1;
                str3 = w1;
                e10Var = e10Var3;
                i = i5;
            }
            f fVar3 = this.c;
            fVar3.c(!F ? 3 : 2, MediaController.y().v0.i0 * 1000, d(s87Var, z6));
            fVar3.e = j3;
            if (s87Var.I3()) {
                int i7 = lka.N0;
                int i8 = i7 != 1 ? i7 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall;
                f fVar4 = this.c;
                str4 = null;
                String M05 = of6.M0(2131745987, null);
                if (TextUtils.isEmpty(M05)) {
                    nf6.i("You must specify a name to build a CustomAction");
                    return;
                }
                fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M05, i8, null));
            } else {
                str4 = null;
            }
            String M06 = of6.M0(!F ? 2131754926 : 2131754925, str4);
            if (s87Var.I3()) {
                builder.addAction(new Notification.Action.Builder(lka.I0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off, of6.M0(2131745037, str4), pendingIntent).build());
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_previous, M03, broadcast).build());
            }
            builder.addAction(new Notification.Action.Builder(!F ? R.drawable.ic_action_pause : R.drawable.ic_action_play, M06, broadcast2).build());
            if (s87Var.I3()) {
                builder.addAction(new Notification.Action.Builder(R.drawable.ic_action_next, M02, pendingIntent3).build());
                int i9 = lka.N0;
                str5 = null;
                builder.addAction(new Notification.Action.Builder(i9 != 1 ? i9 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall, of6.M0(2131745987, null), broadcast4).build());
                w.u0(this.c.b());
                g();
                n17Var = w;
                if (n17Var != null) {
                    n17Var.x0(lka.I0 ? 1 : 0);
                }
                nz3 nz3Var = new nz3((byte) 20);
                String str6 = str3;
                nz3Var.K("android.media.metadata.ALBUM_ARTIST", str6);
                nz3Var.K("android.media.metadata.ARTIST", str6);
                nz3Var.H(L0);
                String str7 = str2;
                nz3Var.K("android.media.metadata.TITLE", str7);
                if (e10Var == null && s87Var.I3()) {
                    e10Var2 = e10Var;
                    str5 = e10Var2.f;
                } else {
                    e10Var2 = e10Var;
                }
                nz3Var.K("android.media.metadata.ALBUM", str5);
                if (bitmap4 != null || bitmap4.isRecycled()) {
                    bitmap3 = bitmap4;
                } else {
                    bitmap3 = bitmap4;
                    nz3Var.G("android.media.metadata.ALBUM_ART", bitmap3);
                }
                w.s0(new MediaMetadataCompat((Bundle) nz3Var.b));
                builder.setVisibility(1);
                Notification build = builder.build();
                if (i < 31) {
                    if (this.h) {
                        ((NotificationManager) getSystemService("notification")).notify(5, build);
                    } else {
                        this.h = true;
                        startForeground(5, build);
                    }
                } else if (F) {
                    stopForeground(false);
                    ((NotificationManager) getSystemService("notification")).notify(5, build);
                } else {
                    startForeground(5, build);
                }
                if (this.a == null) {
                    int e1 = MediaController.y().v0.e1();
                    if (this.e != e1) {
                        this.e = e1;
                        RemoteControlClient.MetadataEditor editMetadata = this.a.editMetadata(true);
                        i2 = 2;
                        editMetadata.putString(2, str6);
                        editMetadata.putString(7, str7);
                        if (e10Var2 != null && !TextUtils.isEmpty(e10Var2.f)) {
                            editMetadata.putString(1, e10Var2.f);
                        }
                        editMetadata.putLong(9, MediaController.y().v0.j0 * j);
                        if (bitmap3 != null) {
                            try {
                                editMetadata.putBitmap(100, bitmap3);
                            } catch (Throwable th) {
                                ue4.g(th, true);
                            }
                        }
                        editMetadata.apply();
                        i3 = 3;
                        ol.e3(new y87(this, (byte) 3), j);
                    } else {
                        i2 = 2;
                        i3 = 3;
                    }
                    boolean z7 = MediaController.y().B0;
                    RemoteControlClient remoteControlClient = this.a;
                    if (z7) {
                        remoteControlClient.setPlaybackState(8);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata2 = remoteControlClient.editMetadata(false);
                    editMetadata2.putLong(9, MediaController.y().v0.j0 * 1000);
                    editMetadata2.apply();
                    this.a.setPlaybackState(MediaController.y().F() ? i2 : i3, Math.max(MediaController.y().v0.i0 * 1000, 100L), MediaController.y().F() ? 0.0f : 1.0f);
                    return;
                }
                return;
            }
        }
        str5 = null;
        w.u0(this.c.b());
        g();
        n17Var = w;
        if (n17Var != null) {
        }
        nz3 nz3Var2 = new nz3((byte) 20);
        String str62 = str3;
        nz3Var2.K("android.media.metadata.ALBUM_ARTIST", str62);
        nz3Var2.K("android.media.metadata.ARTIST", str62);
        nz3Var2.H(L0);
        String str72 = str2;
        nz3Var2.K("android.media.metadata.TITLE", str72);
        if (e10Var == null) {
        }
        e10Var2 = e10Var;
        nz3Var2.K("android.media.metadata.ALBUM", str5);
        if (bitmap4 != null) {
        }
        bitmap3 = bitmap4;
        w.s0(new MediaMetadataCompat((Bundle) nz3Var2.b));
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
                    pe4.H(xgc.t0);
                    File L = pe4.L(fileLocation, null, true, true);
                    if (L.exists()) {
                        float f = i;
                        return br5.H(L.getAbsolutePath(), null, f, f, false);
                    }
                    if (z) {
                        if (z2) {
                            this.n = pe4.s(null, fileLocation);
                            this.f.d0(cr5.l(xgc.t0, 0, user), "", null, null, null, 0);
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
                    pe4.H(xgc.t0);
                    File L2 = pe4.L(fileLocation2, null, true, true);
                    if (L2.exists()) {
                        float f2 = i;
                        return br5.H(L2.getAbsolutePath(), null, f2, f2, false);
                    }
                    if (z) {
                        if (z2) {
                            this.n = pe4.s(null, fileLocation2);
                            this.f.d0(cr5.a(0, chat), "", null, null, null, 0);
                        } else {
                            this.n = null;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ue4.g(th, true);
        }
        if (z) {
            return null;
        }
        wtb.S(this);
        oc0 oc0Var = tLObject instanceof TLRPC.User ? new oc0(0, (TLRPC.User) tLObject) : new oc0((TLRPC.Chat) tLObject);
        oc0Var.r = 1;
        float f3 = i;
        Bitmap createBitmap = Bitmap.createBitmap(ol.M(f3), ol.M(f3), Bitmap.Config.ARGB_8888);
        oc0Var.setBounds(0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        oc0Var.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        if (i == ds7.g2) {
            s87 s87Var = MediaController.y().v0;
            if (s87Var != null) {
                a(s87Var, false);
                return;
            } else {
                stopSelf();
                return;
            }
        }
        if (i == ds7.i2) {
            if (MediaController.y().v0 != null) {
                long round = Math.round(((Float) objArr[1]).floatValue() * r3.j0) * 1000;
                f(round);
                RemoteControlClient remoteControlClient = this.a;
                if (remoteControlClient != null) {
                    remoteControlClient.setPlaybackState(MediaController.y().F() ? 2 : 3, round, MediaController.y().F() ? 0.0f : 1.0f);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ds7.R1) {
            String str3 = (String) objArr[0];
            s87 s87Var2 = MediaController.y().v0;
            if (s87Var2 == null || (str2 = this.n) == null || !str2.equals(str3)) {
                return;
            }
            a(s87Var2, false);
            return;
        }
        if (i == ds7.Y1) {
            String str4 = (String) objArr[0];
            s87 s87Var3 = MediaController.y().v0;
            if (s87Var3 == null || (str = this.n) == null || !str.equals(str4)) {
                return;
            }
            a(s87Var3, false);
        }
    }

    public final Bitmap e(String str, boolean z, boolean z2) {
        File w2 = br5.w(str);
        if (w2.exists()) {
            String absolutePath = w2.getAbsolutePath();
            float f = z ? 600.0f : 100.0f;
            return br5.H(absolutePath, null, f, f, false);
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
        boolean F = MediaController.y().F();
        boolean z = !F;
        if (MediaController.y().B0) {
            f fVar = this.c;
            fVar.c(6, 0L, 1.0f);
            fVar.e = 0L;
        } else {
            s87 s87Var = MediaController.y().v0;
            if (s87Var == null || !s87Var.I3()) {
                j2 = 2360070;
            } else {
                int i = lka.I0 ? R.drawable.player_new_shuffle : R.drawable.player_new_shuffle_off;
                f fVar2 = this.c;
                String M0 = of6.M0(2131745037, null);
                if (TextUtils.isEmpty(M0)) {
                    nf6.i("You must specify a name to build a CustomAction");
                    return;
                } else {
                    fVar2.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.shuffle", M0, i, null));
                    j2 = 2360118;
                }
            }
            f fVar3 = this.c;
            fVar3.c(!F ? 3 : 2, j, d(s87Var, z));
            fVar3.e = j2;
            if (s87Var != null && s87Var.I3()) {
                int i2 = lka.N0;
                int i3 = i2 != 1 ? i2 != 2 ? R.drawable.player_new_repeat_off : R.drawable.player_new_repeatone : R.drawable.player_new_repeatall;
                f fVar4 = this.c;
                String M02 = of6.M0(2131745987, null);
                if (TextUtils.isEmpty(M02)) {
                    nf6.i("You must specify a name to build a CustomAction");
                    return;
                }
                fVar4.a(new PlaybackStateCompat.CustomAction("org.telegram.android.musicplayer.repeat", M02, i3, null));
            }
        }
        w.u0(this.c.b());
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
            ds7.f(i).a(this, ds7.i2);
            ds7.f(i).a(this, ds7.g2);
            ds7.f(i).a(this, ds7.R1);
            ds7.f(i).a(this, ds7.Y1);
        }
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.f = imageReceiver;
        imageReceiver.h1 = new zp6(this, (byte) 17);
        if (w == null) {
            w = new n17(getApplicationContext(), "telegramAudioPlayer", (ComponentName) null, (PendingIntent) null);
        }
        this.c = new f();
        this.d = Bitmap.createBitmap(ol.M(102.0f), ol.M(102.0f), Bitmap.Config.ARGB_8888);
        Drawable drawable = getResources().getDrawable(R.drawable.nocover_big);
        drawable.setBounds(0, 0, this.d.getWidth(), this.d.getHeight());
        drawable.draw(new Canvas(this.d));
        w.q0(new on7(this, b), null);
        w.n0(true);
        g();
        n17 n17Var = w;
        if (n17Var != null) {
            n17Var.x0(lka.I0 ? 1 : 0);
        }
        registerReceiver(this.r, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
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
        n17 n17Var = w;
        if (n17Var != null) {
            n17Var.q0(null, null);
            w.n0(false);
        }
        for (int i = 0; i < 4; i++) {
            ds7.f(i).n(this, ds7.i2);
            ds7.f(i).n(this, ds7.g2);
            ds7.f(i).n(this, ds7.R1);
            ds7.f(i).n(this, ds7.Y1);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if ((getPackageName() + ".STOP_PLAYER").equals(intent.getAction())) {
                    MediaController.y().m(true, true, false, false);
                    return 2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        s87 s87Var = MediaController.y().v0;
        if (s87Var == null) {
            ol.d3(new nf7(this, (byte) 5));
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
                this.a.setTransportControlFlags(ds7.S2);
            } catch (Exception e2) {
                ue4.g(e2, true);
            }
        }
        a(s87Var, false);
        return 1;
    }
}
