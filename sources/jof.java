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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jof {
    public static final hg6 v = new hg6("MediaSessionManager", null);
    public final Context a;
    public final me1 b;
    public final qkd c;
    public final uca d;
    public final uq7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final hn2 h;
    public final hn2 i;
    public final cdf j;
    public final tb9 k;
    public final cwd l;
    public final bjf m;
    public nc9 n;
    public CastDevice o;
    public oz6 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public jof(Context context, me1 me1Var, qkd qkdVar) {
        uq7 uq7Var;
        this.a = context;
        this.b = me1Var;
        this.c = qkdVar;
        hg6 hg6Var = je1.l;
        hze.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        cdf cdfVar = null;
        this.d = je1Var != null ? je1Var.b() : null;
        ke1 ke1Var = me1Var.f;
        this.e = ke1Var == null ? null : ke1Var.d;
        this.m = new bjf(this, (byte) 2);
        String str = ke1Var == null ? null : ke1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = ke1Var == null ? null : ke1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        hn2 hn2Var = new hn2(context);
        this.h = hn2Var;
        hn2Var.f = new obd((Object) this, (byte) 9);
        hn2 hn2Var2 = new hn2(context);
        this.i = hn2Var2;
        hn2Var2.f = new zee(this);
        this.k = new tb9(Looper.getMainLooper(), (byte) 3);
        hg6 hg6Var2 = cdf.u;
        ke1 ke1Var2 = me1Var.f;
        if (ke1Var2 != null && (uq7Var = ke1Var2.d) != null) {
            e1e e1eVar = uq7Var.W;
            if (e1eVar != null) {
                ArrayList a = wof.a(e1eVar);
                int[] b = wof.b(e1eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(hg6Var2.a, hg6Var2.d(bp7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(hg6Var2.a, hg6Var2.d(bp7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(hg6Var2.a, hg6Var2.d(bp7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(hg6Var2.a, hg6Var2.d(bp7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            cdfVar = new cdf(context);
        }
        this.j = cdfVar;
        this.l = new cwd((Object) this, (byte) 4);
    }

    public final void a(nc9 nc9Var, CastDevice castDevice) {
        ComponentName componentName;
        me1 me1Var = this.b;
        ke1 ke1Var = me1Var == null ? null : me1Var.f;
        if (this.q || me1Var == null || ke1Var == null || this.e == null || nc9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = nc9Var;
        nc9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = ke1Var.f;
        byte b = 1;
        if (z) {
            oz6 oz6Var = new oz6(context, "CastMediaSession", componentName, broadcast);
            this.p = oz6Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                qt qtVar = MediaMetadataCompat.d;
                if (qtVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) qtVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    no5.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    oz6Var.o0(new MediaMetadataCompat(bundle));
                }
            }
            oz6Var.l0(new sl7(this, b), null);
            oz6Var.j0(true);
            this.c.T(oz6Var);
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
        kv6 kv6Var;
        boolean z;
        boolean z2;
        a01 a01Var;
        Uri uri;
        ufb ufbVar;
        cw6 c;
        MediaInfo mediaInfo;
        nc9 nc9Var = this.n;
        if (nc9Var != null) {
            int s = nc9Var.s();
            MediaInfo d2 = nc9Var.d();
            if (nc9Var.k() && (c = nc9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!nc9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                cdf cdfVar = this.j;
                if (cdfVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    nc9 nc9Var2 = this.n;
                    oz6 oz6Var = this.p;
                    if (castDevice != null && nc9Var2 != null && oz6Var != null && (d = nc9Var2.d()) != null && (kv6Var = d.d) != null) {
                        ArrayList arrayList = kv6Var.a;
                        g27 e = nc9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = nc9Var2.f() == 2;
                                int i2 = d.b;
                                kv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = kv6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                a01 a01Var2 = new a01(z3, i2, string, str, ((bz6) oz6Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                a01Var = cdfVar.k;
                                if (a01Var != null || z4 != a01Var.a || i2 != a01Var.b || !re1.d(string, (String) a01Var.f) || !re1.d(str, (String) a01Var.g) || z5 != a01Var.c || z6 != a01Var.d) {
                                    cdfVar.k = a01Var2;
                                    cdfVar.b();
                                }
                                ufb ufbVar2 = new ufb((arrayList != null || arrayList.isEmpty()) ? null : (s0d) arrayList.get(0));
                                uri = (Uri) ufbVar2.b;
                                ufbVar = cdfVar.l;
                                if (ufbVar != null || !re1.d(uri, (Uri) ufbVar.b)) {
                                    hn2 hn2Var = cdfVar.i;
                                    hn2Var.f = new nmb(cdfVar, ufbVar2, (byte) 18);
                                    hn2Var.I(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (nc9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    kv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = kv6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    a01 a01Var22 = new a01(z3, i22, string2, str2, ((bz6) oz6Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    a01Var = cdfVar.k;
                                    if (a01Var != null) {
                                    }
                                    cdfVar.k = a01Var22;
                                    cdfVar.b();
                                    ufb ufbVar22 = new ufb((arrayList != null || arrayList.isEmpty()) ? null : (s0d) arrayList.get(0));
                                    uri = (Uri) ufbVar22.b;
                                    ufbVar = cdfVar.l;
                                    if (ufbVar != null) {
                                    }
                                    hn2 hn2Var2 = cdfVar.i;
                                    hn2Var2.f = new nmb(cdfVar, ufbVar22, (byte) 18);
                                    hn2Var2.I(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (nc9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        kv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = kv6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        a01 a01Var222 = new a01(z3, i222, string22, str22, ((bz6) oz6Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        a01Var = cdfVar.k;
                        if (a01Var != null) {
                        }
                        cdfVar.k = a01Var222;
                        cdfVar.b();
                        ufb ufbVar222 = new ufb((arrayList != null || arrayList.isEmpty()) ? null : (s0d) arrayList.get(0));
                        uri = (Uri) ufbVar222.b;
                        ufbVar = cdfVar.l;
                        if (ufbVar != null) {
                        }
                        hn2 hn2Var22 = cdfVar.i;
                        hn2Var22.f = new nmb(cdfVar, ufbVar222, (byte) 18);
                        hn2Var22.I(uri);
                    }
                }
                if (nc9Var.k()) {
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
                nc9 nc9Var = this.n;
                if (nc9Var != null && nc9Var.h()) {
                    g27 e = nc9Var.e();
                    hze.h(e);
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
            nc9 nc9Var2 = this.n;
            if (nc9Var2 != null && nc9Var2.h()) {
                g27 e2 = nc9Var2.e();
                hze.h(e2);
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

    public final Uri d(kv6 kv6Var) {
        ke1 ke1Var = this.b.f;
        if (ke1Var != null) {
            ke1Var.b();
        }
        ArrayList arrayList = kv6Var.a;
        s0d s0dVar = (arrayList == null || arrayList.isEmpty()) ? null : (s0d) kv6Var.a.get(0);
        if (s0dVar == null) {
            return null;
        }
        return s0dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        oz6 oz6Var = this.p;
        if (oz6Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        oz6 oz6Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (oz6Var2 != null && (metadata = ((a) ((do4) oz6Var2.c).b).a.getMetadata()) != null) {
            qt qtVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        ci4 ci4Var = mediaMetadataCompat == null ? new ci4((byte) 16) : new ci4(mediaMetadataCompat);
        ci4Var.S(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        oz6Var.o0(new MediaMetadataCompat((Bundle) ci4Var.b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, ap7 ap7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        uq7 uq7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && uq7Var != null) {
                        long j = uq7Var.c;
                        hg6 hg6Var = wof.a;
                        int i = uq7Var.S;
                        if (j == 10000) {
                            i = uq7Var.T;
                        } else if (j == 30000) {
                            i = uq7Var.U;
                        }
                        int i2 = uq7Var.E;
                        if (j == 10000) {
                            i2 = uq7Var.F;
                        } else if (j == 30000) {
                            i2 = uq7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                no5.i("You must specify an icon resource id to build a CustomAction");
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
                            no5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ap7Var != null) {
                    String str2 = ap7Var.c;
                    int i3 = ap7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                no5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            no5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        no5.i("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && uq7Var != null) {
                        String string2 = context.getResources().getString(uq7Var.V);
                        int i4 = uq7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                no5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            no5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ap7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && uq7Var != null) {
                        String string3 = context.getResources().getString(uq7Var.V);
                        int i5 = uq7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                no5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            no5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ap7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && uq7Var != null) {
                        long j2 = uq7Var.c;
                        hg6 hg6Var2 = wof.a;
                        int i6 = uq7Var.P;
                        if (j2 == 10000) {
                            i6 = uq7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = uq7Var.R;
                        }
                        int i7 = uq7Var.w;
                        if (j2 == 10000) {
                            i7 = uq7Var.x;
                        } else if (j2 == 30000) {
                            i7 = uq7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                no5.i("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            no5.i("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (ap7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (ap7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            tb9 tb9Var = this.k;
            cwd cwdVar = this.l;
            if (cwdVar != null) {
                tb9Var.removeCallbacks(cwdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    tb9Var.postDelayed(cwdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        cdf cdfVar = this.j;
        if (cdfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            hn2 hn2Var = cdfVar.i;
            hn2Var.J();
            hn2Var.f = null;
            NotificationManager notificationManager = cdfVar.b;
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
        oz6 oz6Var;
        kv6 kv6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        oz6 oz6Var2 = this.p;
        if (oz6Var2 != null) {
            bz6 bz6Var = (bz6) oz6Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            nc9 nc9Var = this.n;
            uq7 uq7Var = this.e;
            if (nc9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (nc9Var.s() == 0 || nc9Var.j()) ? 0L : nc9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    e1e e1eVar = uq7Var != null ? uq7Var.W : null;
                    nc9 nc9Var2 = this.n;
                    long j = (nc9Var2 == null || nc9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (e1eVar != null) {
                        ArrayList a = wof.a(e1eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                ap7 ap7Var = (ap7) obj;
                                int i4 = size;
                                String str = ap7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, ap7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (uq7Var != null) {
                        ArrayList arrayList2 = uq7Var.a;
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
            oz6Var2.p0(b);
            if (uq7Var != null && uq7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (uq7Var != null && uq7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                bz6Var.a.setExtras(bundle);
            }
            if (i == 0) {
                oz6Var2.o0(new MediaMetadataCompat(new Bundle()));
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
                    bz6Var.a.setSessionActivity(activity);
                }
            }
            nc9 nc9Var3 = this.n;
            if (nc9Var3 == null || (oz6Var = this.p) == null || mediaInfo == null || (kv6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = kv6Var.b;
            long j2 = nc9Var3.j() ? 0L : mediaInfo.e;
            kv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            kv6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            oz6 oz6Var3 = this.p;
            if (oz6Var3 == null || (metadata = ((a) ((do4) oz6Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                qt qtVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            ci4 ci4Var = mediaMetadataCompat == null ? new ci4((byte) 16) : new ci4(mediaMetadataCompat);
            ci4Var.T(j2);
            if (string != null) {
                ci4Var.U("android.media.metadata.TITLE", string);
                ci4Var.U("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                ci4Var.U("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            oz6Var.o0(new MediaMetadataCompat((Bundle) ci4Var.b));
            Uri d = d(kv6Var);
            if (d != null) {
                this.h.I(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(kv6Var);
            if (d2 != null) {
                this.i.I(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}
