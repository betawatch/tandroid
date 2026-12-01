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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rqf {
    public static final ph6 v = new ph6("MediaSessionManager", null);
    public final Context a;
    public final zd1 b;
    public final and c;
    public final yea d;
    public final ts7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final dn2 h;
    public final dn2 i;
    public final kff j;
    public final ud9 k;
    public final zmd l;
    public final jlf m;
    public oe9 n;
    public CastDevice o;
    public v07 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public rqf(Context context, zd1 zd1Var, and andVar) {
        ts7 ts7Var;
        this.a = context;
        this.b = zd1Var;
        this.c = andVar;
        ph6 ph6Var = wd1.l;
        w1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        kff kffVar = null;
        this.d = wd1Var != null ? wd1Var.b() : null;
        xd1 xd1Var = zd1Var.f;
        this.e = xd1Var == null ? null : xd1Var.d;
        this.m = new jlf(this, (byte) 2);
        String str = xd1Var == null ? null : xd1Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = xd1Var == null ? null : xd1Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        dn2 dn2Var = new dn2(context);
        this.h = dn2Var;
        dn2Var.f = new u3e(this);
        dn2 dn2Var2 = new dn2(context);
        this.i = dn2Var2;
        dn2Var2.f = new jge(this);
        this.k = new ud9(Looper.getMainLooper(), (byte) 3);
        ph6 ph6Var2 = kff.u;
        xd1 xd1Var2 = zd1Var.f;
        if (xd1Var2 != null && (ts7Var = xd1Var2.d) != null) {
            m3e m3eVar = ts7Var.W;
            if (m3eVar != null) {
                ArrayList a = erf.a(m3eVar);
                int[] b = erf.b(m3eVar);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(ph6Var2.a, ph6Var2.d(ar7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(ph6Var2.a, ph6Var2.d(ar7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(ph6Var2.a, ph6Var2.d(ar7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(ph6Var2.a, ph6Var2.d(ar7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            kffVar = new kff(context);
        }
        this.j = kffVar;
        this.l = new zmd((Object) this, (byte) 6);
    }

    public final void a(oe9 oe9Var, CastDevice castDevice) {
        ComponentName componentName;
        zd1 zd1Var = this.b;
        xd1 xd1Var = zd1Var == null ? null : zd1Var.f;
        if (this.q || zd1Var == null || xd1Var == null || this.e == null || oe9Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = oe9Var;
        oe9Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        boolean z = xd1Var.f;
        byte b = 1;
        if (z) {
            v07 v07Var = new v07(context, "CastMediaSession", componentName, broadcast);
            this.p = v07Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.o.d);
                os osVar = MediaMetadataCompat.d;
                if (osVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) osVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    ue6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    v07Var.s0(new MediaMetadataCompat(bundle));
                }
            }
            v07Var.p0(new zm7(this, b), null);
            v07Var.m0(true);
            this.c.T(v07Var);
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
        qw6 qw6Var;
        boolean z;
        boolean z2;
        mz0 mz0Var;
        Uri uri;
        whb whbVar;
        jx6 c;
        MediaInfo mediaInfo;
        oe9 oe9Var = this.n;
        if (oe9Var != null) {
            int s = oe9Var.s();
            MediaInfo d2 = oe9Var.d();
            if (oe9Var.k() && (c = oe9Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!oe9Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                kff kffVar = this.j;
                if (kffVar != null) {
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    oe9 oe9Var2 = this.n;
                    v07 v07Var = this.p;
                    if (castDevice != null && oe9Var2 != null && v07Var != null && (d = oe9Var2.d()) != null && (qw6Var = d.d) != null) {
                        ArrayList arrayList = qw6Var.a;
                        n37 e = oe9Var2.e();
                        if (e != null) {
                            int i = e.G;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z3 = oe9Var2.f() == 2;
                                int i2 = d.b;
                                qw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = qw6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                mz0 mz0Var2 = new mz0(z3, i2, string, str, ((i07) v07Var.b).c, z, z2);
                                boolean z4 = z3;
                                boolean z5 = z;
                                boolean z6 = z2;
                                mz0Var = kffVar.k;
                                if (mz0Var != null || z4 != mz0Var.a || i2 != mz0Var.b || !ee1.d(string, (String) mz0Var.f) || !ee1.d(str, (String) mz0Var.g) || z5 != mz0Var.c || z6 != mz0Var.d) {
                                    kffVar.k = mz0Var2;
                                    kffVar.b();
                                }
                                whb whbVar2 = new whb((arrayList != null || arrayList.isEmpty()) ? null : (c3d) arrayList.get(0));
                                uri = (Uri) whbVar2.b;
                                whbVar = kffVar.l;
                                if (whbVar != null || !ee1.d(uri, (Uri) whbVar.b)) {
                                    dn2 dn2Var = kffVar.i;
                                    dn2Var.f = new pob(kffVar, whbVar2, (byte) 18);
                                    dn2Var.J(uri);
                                }
                            } else {
                                Integer num = (Integer) e.O.get(e.c);
                                if (num != null) {
                                    boolean z7 = num.intValue() > 0;
                                    z = num.intValue() < e.H.size() + (-1);
                                    z2 = z7;
                                    if (oe9Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    qw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = qw6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    mz0 mz0Var22 = new mz0(z3, i22, string2, str2, ((i07) v07Var.b).c, z, z2);
                                    boolean z42 = z3;
                                    boolean z52 = z;
                                    boolean z62 = z2;
                                    mz0Var = kffVar.k;
                                    if (mz0Var != null) {
                                    }
                                    kffVar.k = mz0Var22;
                                    kffVar.b();
                                    whb whbVar22 = new whb((arrayList != null || arrayList.isEmpty()) ? null : (c3d) arrayList.get(0));
                                    uri = (Uri) whbVar22.b;
                                    whbVar = kffVar.l;
                                    if (whbVar != null) {
                                    }
                                    dn2 dn2Var2 = kffVar.i;
                                    dn2Var2.f = new pob(kffVar, whbVar22, (byte) 18);
                                    dn2Var2.J(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (oe9Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        qw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = qw6Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        mz0 mz0Var222 = new mz0(z3, i222, string22, str22, ((i07) v07Var.b).c, z, z2);
                        boolean z422 = z3;
                        boolean z522 = z;
                        boolean z622 = z2;
                        mz0Var = kffVar.k;
                        if (mz0Var != null) {
                        }
                        kffVar.k = mz0Var222;
                        kffVar.b();
                        whb whbVar222 = new whb((arrayList != null || arrayList.isEmpty()) ? null : (c3d) arrayList.get(0));
                        uri = (Uri) whbVar222.b;
                        whbVar = kffVar.l;
                        if (whbVar != null) {
                        }
                        dn2 dn2Var22 = kffVar.i;
                        dn2Var22.f = new pob(kffVar, whbVar222, (byte) 18);
                        dn2Var22.J(uri);
                    }
                }
                if (oe9Var.k()) {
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
                oe9 oe9Var = this.n;
                if (oe9Var != null && oe9Var.h()) {
                    n37 e = oe9Var.e();
                    w1f.h(e);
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
            oe9 oe9Var2 = this.n;
            if (oe9Var2 != null && oe9Var2.h()) {
                n37 e2 = oe9Var2.e();
                w1f.h(e2);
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

    public final Uri d(qw6 qw6Var) {
        xd1 xd1Var = this.b.f;
        if (xd1Var != null) {
            xd1Var.b();
        }
        ArrayList arrayList = qw6Var.a;
        c3d c3dVar = (arrayList == null || arrayList.isEmpty()) ? null : (c3d) qw6Var.a.get(0);
        if (c3dVar == null) {
            return null;
        }
        return c3dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        MediaMetadata metadata;
        v07 v07Var = this.p;
        if (v07Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        v07 v07Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (v07Var2 != null && (metadata = ((a) ((ap4) v07Var2.c).b).a.getMetadata()) != null) {
            os osVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        tq3 tq3Var = mediaMetadataCompat == null ? new tq3() : new tq3(mediaMetadataCompat);
        tq3Var.O(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        v07Var.s0(new MediaMetadataCompat((Bundle) tq3Var.a));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, zq7 zq7Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        ts7 ts7Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && ts7Var != null) {
                        long j = ts7Var.c;
                        ph6 ph6Var = erf.a;
                        int i = ts7Var.S;
                        if (j == 10000) {
                            i = ts7Var.T;
                        } else if (j == 30000) {
                            i = ts7Var.U;
                        }
                        int i2 = ts7Var.E;
                        if (j == 10000) {
                            i2 = ts7Var.F;
                        } else if (j == 30000) {
                            i2 = ts7Var.G;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                ue6.j("You must specify an icon resource id to build a CustomAction");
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
                            ue6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (zq7Var != null) {
                    String str2 = zq7Var.c;
                    int i3 = zq7Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                ue6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            ue6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        ue6.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && ts7Var != null) {
                        String string2 = context.getResources().getString(ts7Var.V);
                        int i4 = ts7Var.H;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                ue6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ue6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (zq7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && ts7Var != null) {
                        String string3 = context.getResources().getString(ts7Var.V);
                        int i5 = ts7Var.H;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                ue6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ue6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (zq7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && ts7Var != null) {
                        long j2 = ts7Var.c;
                        ph6 ph6Var2 = erf.a;
                        int i6 = ts7Var.P;
                        if (j2 == 10000) {
                            i6 = ts7Var.Q;
                        } else if (j2 == 30000) {
                            i6 = ts7Var.R;
                        }
                        int i7 = ts7Var.w;
                        if (j2 == 10000) {
                            i7 = ts7Var.x;
                        } else if (j2 == 30000) {
                            i7 = ts7Var.y;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                ue6.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            ue6.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (zq7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (zq7Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            ud9 ud9Var = this.k;
            zmd zmdVar = this.l;
            if (zmdVar != null) {
                ud9Var.removeCallbacks(zmdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    ud9Var.postDelayed(zmdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        kff kffVar = this.j;
        if (kffVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            dn2 dn2Var = kffVar.i;
            dn2Var.K();
            dn2Var.f = null;
            NotificationManager notificationManager = kffVar.b;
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
        v07 v07Var;
        qw6 qw6Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        v07 v07Var2 = this.p;
        if (v07Var2 != null) {
            i07 i07Var = (i07) v07Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            oe9 oe9Var = this.n;
            ts7 ts7Var = this.e;
            if (oe9Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (oe9Var.s() == 0 || oe9Var.j()) ? 0L : oe9Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    m3e m3eVar = ts7Var != null ? ts7Var.W : null;
                    oe9 oe9Var2 = this.n;
                    long j = (oe9Var2 == null || oe9Var2.j() || this.n.n()) ? 0L : 256L;
                    if (m3eVar != null) {
                        ArrayList a = erf.a(m3eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                zq7 zq7Var = (zq7) obj;
                                int i4 = size;
                                String str = zq7Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, zq7Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (ts7Var != null) {
                        ArrayList arrayList2 = ts7Var.a;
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
            v07Var2.t0(b);
            if (ts7Var != null && ts7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (ts7Var != null && ts7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                i07Var.a.setExtras(bundle);
            }
            if (i == 0) {
                v07Var2.s0(new MediaMetadataCompat(new Bundle()));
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
                    i07Var.a.setSessionActivity(activity);
                }
            }
            oe9 oe9Var3 = this.n;
            if (oe9Var3 == null || (v07Var = this.p) == null || mediaInfo == null || (qw6Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = qw6Var.b;
            long j2 = oe9Var3.j() ? 0L : mediaInfo.e;
            qw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            qw6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            v07 v07Var3 = this.p;
            if (v07Var3 == null || (metadata = ((a) ((ap4) v07Var3.c).b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                os osVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            tq3 tq3Var = mediaMetadataCompat == null ? new tq3() : new tq3(mediaMetadataCompat);
            tq3Var.Q(j2);
            if (string != null) {
                tq3Var.R("android.media.metadata.TITLE", string);
                tq3Var.R("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                tq3Var.R("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            v07Var.s0(new MediaMetadataCompat((Bundle) tq3Var.a));
            Uri d = d(qw6Var);
            if (d != null) {
                this.h.J(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(0, null);
            }
            Uri d2 = d(qw6Var);
            if (d2 != null) {
                this.i.J(d2);
            } else {
                e(3, bitmap);
            }
        }
    }
}
