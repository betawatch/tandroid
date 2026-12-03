// default package

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rrf {
    public static final ki6 v = new ki6("MediaSessionManager", null);
    public final Context a;
    public final me1 b;
    public final aod c;
    public final ofa d;
    public final kt7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final sn2 h;
    public final sn2 i;
    public final kgf j;
    public final le9 k;
    public final znd l;
    public final jmf m;
    public ff9 n;
    public CastDevice o;
    public p17 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public rrf(Context context, me1 me1Var, aod aodVar) {
        kt7 kt7Var;
        this.a = context;
        this.b = me1Var;
        this.c = aodVar;
        ki6 ki6Var = je1.l;
        u2f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        kgf kgfVar = null;
        this.d = je1Var != null ? je1Var.b() : null;
        ke1 ke1Var = me1Var.f;
        this.e = ke1Var == null ? null : ke1Var.d;
        this.m = new jmf(this, (byte) 2);
        String str = ke1Var == null ? null : ke1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = ke1Var == null ? null : ke1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        sn2 sn2Var = new sn2(context);
        this.h = sn2Var;
        sn2Var.f = new wed((Object) this, (byte) 9);
        sn2 sn2Var2 = new sn2(context);
        this.i = sn2Var2;
        sn2Var2.f = new gxd(this);
        this.k = new le9(Looper.getMainLooper(), (byte) 3);
        ki6 ki6Var2 = kgf.u;
        ke1 ke1Var2 = me1Var.f;
        if (ke1Var2 != null && (kt7Var = ke1Var2.d) != null) {
            m4e m4eVar = kt7Var.W;
            if (m4eVar != null) {
                ArrayList a = esf.a(m4eVar);
                int[] b = esf.b(m4eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(ki6Var2.a, ki6Var2.d(rr7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(ki6Var2.a, ki6Var2.d(rr7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(ki6Var2.a, ki6Var2.d(rr7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(ki6Var2.a, ki6Var2.d(rr7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            kgfVar = new kgf(context);
        }
        this.j = kgfVar;
        this.l = new znd((Object) this, (byte) 6);
    }

    public final void a(ff9 ff9Var, CastDevice castDevice) {
        ComponentName componentName;
        me1 me1Var = this.b;
        ke1 ke1Var = me1Var == null ? null : me1Var.f;
        if (this.q || me1Var == null || ke1Var == null || this.e == null || ff9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = ff9Var;
        ff9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = ke1Var.f;
        byte b = 1;
        if (z) {
            p17 p17Var = new p17(context, "CastMediaSession", componentName, broadcast);
            this.p = p17Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                ct ctVar = MediaMetadataCompat.d;
                if (ctVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ctVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    pf6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    p17Var.s0(new MediaMetadataCompat(bundle));
                }
            }
            p17Var.q0(new pn7(this, b), null);
            p17Var.n0(true);
            this.c.T(p17Var);
        }
        this.q = true;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        MediaInfo d;
        kx6 kx6Var;
        boolean z;
        boolean z2;
        zz0 zz0Var;
        Uri uri;
        jpb jpbVar;
        cy6 c;
        MediaInfo mediaInfo;
        ff9 ff9Var = this.n;
        if (ff9Var != null) {
            int s = ff9Var.s();
            MediaInfo d2 = ff9Var.d();
            if (ff9Var.k() && (c = ff9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!ff9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                kgf kgfVar = this.j;
                if (kgfVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    ff9 ff9Var2 = this.n;
                    p17 p17Var = this.p;
                    if (castDevice != null && ff9Var2 != null && p17Var != null && (d = ff9Var2.d()) != null && (kx6Var = d.d) != null) {
                        ArrayList arrayList = kx6Var.a;
                        h47 e = ff9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = ff9Var2.f() == 2;
                                int i2 = d.b;
                                kx6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = kx6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                zz0 zz0Var2 = new zz0(z3, i2, string, str, ((c17) p17Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                zz0Var = kgfVar.k;
                                if (zz0Var != null || z4 != zz0Var.a || i2 != zz0Var.b || !re1.d(string, (String) zz0Var.f) || !re1.d(str, (String) zz0Var.g) || z5 != zz0Var.c || z6 != zz0Var.d) {
                                    kgfVar.k = zz0Var2;
                                    kgfVar.b();
                                }
                                jpb jpbVar2 = new jpb((arrayList != null || arrayList.isEmpty()) ? null : (c4d) arrayList.get(0));
                                uri = (Uri) jpbVar2.b;
                                jpbVar = kgfVar.l;
                                if (jpbVar != null || !re1.d(uri, (Uri) jpbVar.b)) {
                                    sn2 sn2Var = kgfVar.i;
                                    sn2Var.f = new qib(kgfVar, jpbVar2, (byte) 20);
                                    sn2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (ff9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    kx6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = kx6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    zz0 zz0Var22 = new zz0(z3, i22, string2, str2, ((c17) p17Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    zz0Var = kgfVar.k;
                                    if (zz0Var != null) {
                                    }
                                    kgfVar.k = zz0Var22;
                                    kgfVar.b();
                                    jpb jpbVar22 = new jpb((arrayList != null || arrayList.isEmpty()) ? null : (c4d) arrayList.get(0));
                                    uri = (Uri) jpbVar22.b;
                                    jpbVar = kgfVar.l;
                                    if (jpbVar != null) {
                                    }
                                    sn2 sn2Var2 = kgfVar.i;
                                    sn2Var2.f = new qib(kgfVar, jpbVar22, (byte) 20);
                                    sn2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (ff9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        kx6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = kx6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        zz0 zz0Var222 = new zz0(z3, i222, string22, str22, ((c17) p17Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        zz0Var = kgfVar.k;
                        if (zz0Var != null) {
                        }
                        kgfVar.k = zz0Var222;
                        kgfVar.b();
                        jpb jpbVar222 = new jpb((arrayList != null || arrayList.isEmpty()) ? null : (c4d) arrayList.get(0));
                        uri = (Uri) jpbVar222.b;
                        jpbVar = kgfVar.l;
                        if (jpbVar != null) {
                        }
                        sn2 sn2Var22 = kgfVar.i;
                        sn2Var22.f = new qib(kgfVar, jpbVar222, (byte) 20);
                        sn2Var22.J(uri);
                    }
                }
                if (ff9Var.k()) {
                    return;
                }
                g(true);
            }
        }
    }

    public final long c(String str, int i, Bundle bundle) {
        long j;
        int hashCode = str.hashCode();
        if (hashCode != -945151566) {
            if (hashCode != -945080078) {
                if (hashCode == 235550565 && str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    int i2 = 3;
                    if (i == 3) {
                        j = 514;
                    } else {
                        i2 = i;
                        j = 512;
                    }
                    if (i2 != 2) {
                        return j;
                    }
                    return 516L;
                }
            } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                ff9 ff9Var = this.n;
                if (ff9Var != null && ff9Var.h()) {
                    h47 e = ff9Var.e();
                    u2f.h(e);
                    if ((e.n & 128) != 0 || e.G != 0) {
                        return 16L;
                    }
                    Integer num = (Integer) e.O.get(e.c);
                    if (num != null && num.intValue() > 0) {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
            ff9 ff9Var2 = this.n;
            if (ff9Var2 != null && ff9Var2.h()) {
                h47 e2 = ff9Var2.e();
                u2f.h(e2);
                if ((e2.n & 64) != 0 || e2.G != 0) {
                    return 32L;
                }
                Integer num2 = (Integer) e2.O.get(e2.c);
                if (num2 != null && num2.intValue() < e2.H.size() - 1) {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(kx6 kx6Var) {
        ke1 ke1Var = this.b.f;
        if (ke1Var != null) {
            ke1Var.b();
        }
        ArrayList arrayList = kx6Var.a;
        c4d c4dVar = (arrayList == null || arrayList.isEmpty()) ? null : (c4d) kx6Var.a.get(0);
        if (c4dVar == null) {
            return null;
        }
        return c4dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        p17 p17Var = this.p;
        if (p17Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        p17 p17Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (p17Var2 != null && (metadata = ((a) ((up4) p17Var2.c).b).a.getMetadata()) != null) {
            ct ctVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        oz3 oz3Var = mediaMetadataCompat == null ? new oz3((byte) 20) : new oz3(mediaMetadataCompat);
        oz3Var.G(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        p17Var.s0(new MediaMetadataCompat((Bundle) oz3Var.b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, qr7 qr7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        kt7 kt7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && kt7Var != null) {
                        long j = kt7Var.c;
                        ki6 ki6Var = esf.a;
                        int i = kt7Var.S;
                        if (j == 10000) {
                            i = kt7Var.T;
                        } else if (j == 30000) {
                            i = kt7Var.U;
                        }
                        int i2 = kt7Var.E;
                        if (j == 10000) {
                            i2 = kt7Var.F;
                        } else if (j == 30000) {
                            i2 = kt7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                pf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_REWIND, string, i2, null);
                                this.s = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                    fVar.a(customAction4);
                                    break;
                                }
                            }
                        } else {
                            pf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qr7Var != null) {
                    String str2 = qr7Var.c;
                    int i3 = qr7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                pf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            pf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        pf6.i("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && kt7Var != null) {
                        String string2 = context.getResources().getString(kt7Var.V);
                        int i4 = kt7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                pf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            pf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qr7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && kt7Var != null) {
                        String string3 = context.getResources().getString(kt7Var.V);
                        int i5 = kt7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                pf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            pf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qr7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && kt7Var != null) {
                        long j2 = kt7Var.c;
                        ki6 ki6Var2 = esf.a;
                        int i6 = kt7Var.P;
                        if (j2 == 10000) {
                            i6 = kt7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = kt7Var.R;
                        }
                        int i7 = kt7Var.w;
                        if (j2 == 10000) {
                            i7 = kt7Var.x;
                        } else if (j2 == 30000) {
                            i7 = kt7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                pf6.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            pf6.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (qr7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (qr7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            le9 le9Var = this.k;
            znd zndVar = this.l;
            if (zndVar != null) {
                le9Var.removeCallbacks(zndVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    le9Var.postDelayed(zndVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        kgf kgfVar = this.j;
        if (kgfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            sn2 sn2Var = kgfVar.i;
            sn2Var.K();
            sn2Var.f = null;
            NotificationManager notificationManager = kgfVar.b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    public final void i() {
        if (this.b.h) {
            this.k.removeCallbacks(this.l);
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
        }
    }

    public final void j(int i, MediaInfo mediaInfo) {
        PlaybackStateCompat b;
        p17 p17Var;
        kx6 kx6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        p17 p17Var2 = this.p;
        if (p17Var2 != null) {
            c17 c17Var = (c17) p17Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ff9 ff9Var = this.n;
            kt7 kt7Var = this.e;
            if (ff9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (ff9Var.s() == 0 || ff9Var.j()) ? 0L : ff9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    m4e m4eVar = kt7Var != null ? kt7Var.W : null;
                    ff9 ff9Var2 = this.n;
                    long j = (ff9Var2 == null || ff9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (m4eVar != null) {
                        ArrayList a = esf.a(m4eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                qr7 qr7Var = (qr7) obj;
                                int i4 = size;
                                String str = qr7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, qr7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (kt7Var != null) {
                        ArrayList arrayList2 = kt7Var.a;
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            ArrayList arrayList3 = arrayList2;
                            String str2 = (String) obj2;
                            if (TextUtils.equals(str2, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                i2 = size2;
                                j |= c(str2, i, bundle);
                            } else {
                                i2 = size2;
                                f(fVar, str2, null);
                            }
                            size2 = i2;
                            arrayList2 = arrayList3;
                        }
                    }
                    fVar.e = j;
                    b = fVar.b();
                }
            }
            p17Var2.u0(b);
            if (kt7Var != null && kt7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (kt7Var != null && kt7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                c17Var.a.setExtras(bundle);
            }
            if (i == 0) {
                p17Var2.s0(new MediaMetadataCompat(new Bundle()));
                return;
            }
            if (this.n != null) {
                ComponentName componentName = this.f;
                if (componentName == null) {
                    activity = null;
                } else {
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    activity = PendingIntent.getActivity(this.a, 0, intent, 201326592);
                }
                if (activity != null) {
                    c17Var.a.setSessionActivity(activity);
                }
            }
            ff9 ff9Var3 = this.n;
            if (ff9Var3 == null || (p17Var = this.p) == null || mediaInfo == null || (kx6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = kx6Var.b;
            long j2 = ff9Var3.j() ? 0L : mediaInfo.e;
            kx6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            kx6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            p17 p17Var3 = this.p;
            if (p17Var3 == null || (metadata = ((a) ((up4) p17Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                ct ctVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            oz3 oz3Var = mediaMetadataCompat == null ? new oz3((byte) 20) : new oz3(mediaMetadataCompat);
            oz3Var.H(j2);
            if (string != null) {
                oz3Var.K("android.media.metadata.TITLE", string);
                oz3Var.K("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                oz3Var.K("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            p17Var.s0(new MediaMetadataCompat((Bundle) oz3Var.b));
            Uri d = d(kx6Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(kx6Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}
