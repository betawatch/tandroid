// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class n27 extends a17 {
    public static final int B;
    public fl8 A;
    public final o17 g;
    public final bt h;
    public final bt i;
    public final v17 j;
    public final ls9 k;
    public final x70 l;
    public final d1 m;
    public final boolean n;
    public final ik o;
    public final n17 p;
    public final hk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public x70 u;
    public byte v;
    public final Bundle w;
    public js5 x;
    public js5 y;
    public vea z;

    static {
        B = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n27(v17 v17Var, Uri uri, Handler handler, Bundle bundle, te9 te9Var, te9 te9Var2, vea veaVar, fl8 fl8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        n17 n17Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = v17Var;
        boolean z2 = true;
        this.s = true;
        this.x = te9Var;
        this.y = te9Var2;
        this.z = veaVar;
        this.A = fl8Var;
        this.w = new Bundle(bundle2);
        this.h = new bt(0);
        this.i = new bt(0);
        Context context = v17Var.f;
        this.k = ls9.F(context);
        this.l = new x70(this);
        o17 o17Var = new o17(v17Var);
        this.g = o17Var;
        this.t = 300000;
        this.m = new d1(v17Var.l.getLooper(), o17Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = hic.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!te9Var2.isEmpty()) {
                        o0();
                    }
                    PackageManager packageManager = context.getPackageManager();
                    Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent.setPackage(context.getPackageName());
                    queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (queryBroadcastReceivers.size() != 1) {
                        ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                        componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                    } else {
                        if (queryBroadcastReceivers.size() > 1) {
                            bmd.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
                        }
                        componentName = null;
                    }
                    this.r = componentName;
                    if (componentName != null || i < 31) {
                        i0 = i0(context, "androidx.media3.session.MediaLibraryService");
                        i0 = i0 == null ? i0(context, "androidx.media3.session.MediaSessionService") : i0;
                        if (i0 != null || i0.equals(componentName)) {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                        i0 = componentName;
                    }
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
                    if (i0 != null) {
                        hk hkVar = new hk(this, (byte) 9);
                        this.q = hkVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = hic.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(hkVar, intentFilter);
                        } else {
                            context.registerReceiver(hkVar, intentFilter, 4);
                        }
                        intent2.setPackage(context.getPackageName());
                        foregroundService = PendingIntent.getBroadcast(context, 0, intent2, B);
                        i0 = new ComponentName(context, context.getClass());
                    } else {
                        intent2.setComponent(i0);
                        int i2 = B;
                        foregroundService = z2 ? i >= 26 ? PendingIntent.getForegroundService(context, 0, intent2, i2) : PendingIntent.getService(context, 0, intent2, i2) : PendingIntent.getBroadcast(context, 0, intent2, i2);
                        this.q = null;
                    }
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", v17Var.i});
                    if (i >= 31) {
                        pendingIntent = foregroundService;
                        componentName2 = i0;
                        bundle3 = bundle;
                        str = join;
                    } else {
                        componentName2 = null;
                        pendingIntent = null;
                        str = join;
                        bundle3 = bundle;
                    }
                    n17Var = new n17(context, str, componentName2, pendingIntent, bundle3);
                    this.p = n17Var;
                    if (i >= 31 && componentName != null) {
                        uy.B(n17Var, componentName);
                    }
                    n17Var.Q(this, handler);
                    this.o = z ? new ik(context, new w17(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!te9Var2.isEmpty()) {
        }
        PackageManager packageManager2 = context.getPackageManager();
        Intent intent3 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent3.setPackage(context.getPackageName());
        queryBroadcastReceivers = packageManager2.queryBroadcastReceivers(intent3, 0);
        if (queryBroadcastReceivers.size() != 1) {
        }
        this.r = componentName;
        if (componentName != null) {
        }
        i0 = i0(context, "androidx.media3.session.MediaLibraryService");
        if (i0 == null) {
        }
        if (i0 != null) {
        }
        z2 = false;
        Intent intent22 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (i0 != null) {
        }
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", v17Var.i});
        if (i >= 31) {
        }
        n17Var = new n17(context, str, componentName2, pendingIntent, bundle3);
        this.p = n17Var;
        if (i >= 31) {
            uy.B(n17Var, componentName);
        }
        n17Var.Q(this, handler);
        this.o = z ? new ik(context, new w17(this, (byte) 0)) : null;
    }

    public static cx6 e0(String str, Uri uri, String str2, Bundle bundle) {
        pw6 pw6Var = new pw6();
        if (str == null) {
            str = "";
        }
        pw6Var.a = str;
        no3 no3Var = new no3((byte) 17, false);
        no3Var.b = uri;
        no3Var.c = str2;
        no3Var.d = bundle;
        pw6Var.i = new yw6(no3Var);
        return pw6Var.a();
    }

    public static ComponentName i0(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // a17
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // a17
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // a17
    public final void E(kw6 kw6Var) {
        if (kw6Var == null) {
            return;
        }
        g0(20, new e27(this, kw6Var, (byte) 1), ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void F() {
        g0(11, new z17(this, (byte) 4), ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void G(long j) {
        g0(5, new y17(this, j, (byte) 1), ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new m27() { // from class: i27
            @Override // m27
            public final void a(u07 u07Var) {
                v17 v17Var = n27.this.j;
                v17Var.t();
                v17Var.t.e(f);
            }
        }, ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void K(e89 e89Var) {
        L(e89Var);
    }

    @Override // a17
    public final void L(e89 e89Var) {
        c89 c = k66.c(e89Var);
        if (c != null) {
            h0(null, 40010, new z17(this, c), ((d17) this.p.b).c());
            return;
        }
        bmd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + e89Var);
    }

    @Override // a17
    public final void M(int i) {
        g0(15, new b27(this, i, (byte) 0), ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void P(int i) {
        g0(14, new b27(this, i, (byte) 1), ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void S() {
        v17 v17Var = this.j;
        v17Var.t();
        boolean m0 = v17Var.t.m0(9);
        n17 n17Var = this.p;
        if (m0) {
            g0(9, new z17(this, (byte) 10), ((d17) n17Var.b).c(), true);
        } else {
            g0(8, new z17(this, (byte) 11), ((d17) n17Var.b).c(), true);
        }
    }

    @Override // a17
    public final void V() {
        v17 v17Var = this.j;
        v17Var.t();
        boolean m0 = v17Var.t.m0(7);
        n17 n17Var = this.p;
        if (m0) {
            g0(7, new z17(this, (byte) 2), ((d17) n17Var.b).c(), true);
        } else {
            g0(6, new z17(this, (byte) 3), ((d17) n17Var.b).c(), true);
        }
    }

    @Override // a17
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new y17(this, j, (byte) 0), ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void b0() {
        g0(3, new z17(this, (byte) 8), ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void c(kw6 kw6Var) {
        if (kw6Var != null) {
            g0(20, new a27(this, kw6Var, -1), ((d17) this.p.b).c(), false);
        }
    }

    @Override // a17
    public final void d(kw6 kw6Var, int i) {
        if (kw6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new a27(this, kw6Var, i), ((d17) this.p.b).c(), false);
            }
        }
    }

    @Override // a17
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final uea ueaVar = new uea(str, Bundle.EMPTY);
            h0(ueaVar, 0, new m27(ueaVar, bundle, resultReceiver) { // from class: c27
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // m27
                public final void a(u07 u07Var) {
                    v17 v17Var = n27.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    xr5 m = v17Var.m(u07Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new mr6(m, resultReceiver2, (byte) 13), nq3.a);
                    }
                }
            }, ((d17) this.p.b).c());
            return;
        }
        xfa xfaVar = this.j.j;
        xfaVar.getClass();
        Bundle bundle2 = new Bundle();
        yfa yfaVar = xfaVar.a;
        bundle2.putInt(xfa.b, 0);
        String str2 = xfa.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(yfa.f, yfaVar.a);
        bundle3.putInt(yfa.g, 0);
        bundle3.putInt(yfa.h, 1011001300);
        bundle3.putString(yfa.i, yfaVar.b);
        bundle3.putString(yfa.j, "");
        bundle3.putBinder(yfa.l, yfaVar.c);
        bundle3.putParcelable(yfa.k, null);
        bundle3.putBundle(yfa.m, yfaVar.d);
        bundle3.putInt(yfa.n, 10);
        MediaSession.Token token = yfaVar.e;
        if (token != null) {
            bundle3.putParcelable(yfa.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final yk8 f0(ul8 ul8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        f84 U = ul8Var.U();
        boolean z = ul8Var.m0(16) && !ul8Var.P0();
        boolean z2 = U != null || hic.d0(ul8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = k66.a;
            if (ul8Var.U() != null) {
                i = 7;
            } else {
                int h = ul8Var.h();
                if (h == 1) {
                    i = 0;
                } else if (h == 2) {
                    if (!z2) {
                        i = 6;
                    }
                    i = 2;
                } else if (h == 3) {
                    if (!z2) {
                        i = 3;
                    }
                    i = 2;
                } else {
                    if (h != 4) {
                        of6.i(dn9.k(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        fl8 a = k0f.a(this.A, ul8Var.q());
        long j4 = 128;
        int i7 = 0;
        while (i7 < a.a.a.size()) {
            int a2 = a.a.a(i7);
            Object obj2 = obj;
            if (a2 == 1) {
                j3 = z2 ? 516L : 514L;
            } else if (a2 == 2) {
                j3 = 16384;
            } else if (a2 == 3) {
                j3 = 1;
            } else if (a2 != 31) {
                switch (a2) {
                    case 5:
                        j3 = 256;
                        break;
                    case 6:
                    case 7:
                        j3 = 16;
                        break;
                    case 8:
                    case 9:
                        j3 = 32;
                        break;
                    case 10:
                        j3 = 4096;
                        break;
                    case 11:
                        j3 = 8;
                        break;
                    case 12:
                        j3 = 64;
                        break;
                    case 13:
                        j3 = 4194304;
                        break;
                    case 14:
                        j3 = 2621440;
                        break;
                    case 15:
                        j3 = 262144;
                        break;
                    default:
                        j3 = 0;
                        break;
                }
            } else {
                j3 = 240640;
            }
            j4 |= j3;
            i7++;
            obj = obj2;
        }
        yk8 yk8Var = obj;
        if (!this.y.isEmpty() && ro2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && ro2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (ul8Var.m0(17)) {
            int l0 = ul8Var.l0();
            int i8 = k66.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = ul8Var.i().a;
        float f2 = (ul8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        cx6 S0 = ul8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = ul8Var.k();
            j6 = ul8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            ro2 ro2Var = (ro2) this.x.get(i9);
            uea ueaVar = ro2Var.a;
            Bundle bundle2 = ro2Var.d;
            if (ueaVar != null) {
                Bundle bundle3 = ueaVar.c;
                String str3 = ueaVar.b;
                if (ro2Var.f && ueaVar.a == 0) {
                    vea veaVar = this.z;
                    if ((ueaVar != null && veaVar.a.contains(ueaVar)) || (((i5 = ro2Var.b) != -1 && a.a(i5)) || ro2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            of6.i("You must specify an action to build a CustomAction");
                            return yk8Var;
                        }
                        of6.i("You must specify a name to build a CustomAction");
                        return yk8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = k66.a;
            int i11 = U.a;
            if (i11 == -110) {
                i4 = 8;
            } else if (i11 == -109) {
                i4 = 11;
            } else if (i11 == -6) {
                i4 = 2;
            } else if (i11 == -2) {
                i4 = 1;
            } else if (i11 != 1) {
                switch (i11) {
                    case -107:
                        i4 = 9;
                        break;
                    case -106:
                        i4 = 7;
                        break;
                    case -105:
                        i4 = 6;
                        break;
                    case -104:
                        i4 = 5;
                        break;
                    case -103:
                        i4 = 4;
                        break;
                    case -102:
                        i4 = 3;
                        break;
                    default:
                        i4 = 0;
                        break;
                }
            } else {
                i4 = 10;
            }
            i3 = i4;
            str = U.getMessage();
        } else {
            str = yk8Var;
            i3 = 0;
        }
        return new yk8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // a17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str, Bundle bundle) {
        boolean z;
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        uea ueaVar = new uea(str, bundle);
        boolean i = ro2.i(str);
        n17 n17Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(ueaVar, 0, new z17(this, ueaVar, bundle), ((d17) n17Var.b).c());
            return;
        }
        try {
            ro2 c = ro2.c(ueaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                bmd.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            uea ueaVar2 = c.a;
            if (ueaVar2 != null) {
                w2f.p(ueaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new z17(this, (c89) obj), ((d17) n17Var.b).c());
                return;
            }
            v17 v17Var = this.j;
            v17Var.t();
            ul8 ul8Var = v17Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!ul8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new z17(this, (byte) 6), ((d17) n17Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new e27(this, c, objArr == true ? 1 : 0), ((d17) n17Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((cx6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            bmd.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(ueaVar.b), e);
        }
    }

    public final void g0(int i, m27 m27Var, o27 o27Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (o27Var != null) {
            m0(new dm3(this, o27Var, i, m27Var, z));
            return;
        }
        bmd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // a17
    public final void h() {
        g0(12, new z17(this, (byte) 5), ((d17) this.p.b).c(), true);
    }

    public final void h0(final uea ueaVar, final int i, final m27 m27Var, final o27 o27Var) {
        if (o27Var != null) {
            m0(new Runnable() { // from class: d27
                @Override // java.lang.Runnable
                public final void run() {
                    final n27 n27Var = n27.this;
                    final uea ueaVar2 = ueaVar;
                    final char c = i;
                    final m27 m27Var2 = m27Var;
                    n27Var.j0(o27Var, new m27() { // from class: g27
                        @Override // m27
                        public final void a(u07 u07Var) {
                            m27 m27Var3 = m27Var2;
                            o17 o17Var = n27.this.g;
                            uea ueaVar3 = ueaVar2;
                            if (ueaVar3 != null) {
                                if (!o17Var.d0(u07Var, ueaVar3)) {
                                    return;
                                }
                            } else if (!o17Var.c0(u07Var, c)) {
                                return;
                            }
                            try {
                                m27Var3.a(u07Var);
                            } catch (RemoteException e) {
                                bmd.g("MediaSessionLegacyStub", "Exception in " + u07Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = ueaVar;
        if (ueaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        bmd.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // a17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        o27 c = ((d17) this.p.b).c();
        c.getClass();
        u07 u07Var = new u07(c, 0, 0, false, null, Bundle.EMPTY);
        v17 v17Var = this.j;
        n27 n27Var = v17Var.h;
        Context context = v17Var.f;
        s17 s17Var = v17Var.d;
        KeyEvent a = uoe.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            v17Var.t();
            v17Var.e.getClass();
            if (a.getAction() != 0) {
                int keyCode = a.getKeyCode();
                if (keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 272 && keyCode != 273) {
                    switch (keyCode) {
                    }
                    return true;
                }
                return true;
            }
            int keyCode2 = a.getKeyCode();
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.leanback");
            jl6 jl6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                jl6 jl6Var2 = s17Var.a;
                if (jl6Var2 != null) {
                    s17Var.removeCallbacks(jl6Var2);
                    jl6 jl6Var3 = s17Var.a;
                    s17Var.a = null;
                    jl6Var = jl6Var3;
                }
                if (jl6Var != null) {
                    hic.X(s17Var, jl6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                jl6 jl6Var4 = s17Var.a;
                if (jl6Var4 != null) {
                    s17Var.removeCallbacks(jl6Var4);
                    jl6 jl6Var5 = s17Var.a;
                    s17Var.a = null;
                    jl6Var = jl6Var5;
                }
                if (jl6Var != null) {
                    hic.X(s17Var, jl6Var);
                }
            } else {
                jl6 jl6Var6 = s17Var.a;
                if (jl6Var6 == null) {
                    jl6 jl6Var7 = new jl6((Object) s17Var, (Object) u07Var, (Object) a, (byte) 10);
                    s17Var.a = jl6Var7;
                    s17Var.postDelayed(jl6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (jl6Var6 != null) {
                    s17Var.removeCallbacks(jl6Var6);
                    s17Var.a = null;
                }
                z = true;
                if (!v17Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || v17Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    n27Var.S();
                    return true;
                }
            }
            z = false;
            if (!v17Var.x) {
            }
        }
        return false;
    }

    public final void j0(o27 o27Var, m27 m27Var) {
        if (this.j.i()) {
            return;
        }
        if (!((d17) this.p.b).a.isActive()) {
            bmd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + o27Var.a.b);
            return;
        }
        u07 N = this.g.N(o27Var);
        if (N != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, N);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, N), j);
            try {
                m27Var.a(N);
                return;
            } catch (RemoteException e) {
                bmd.g("MediaSessionLegacyStub", "Exception in " + N, e);
                return;
            }
        }
        if (this.h.containsKey(o27Var)) {
            List list = (List) this.i.get(o27Var);
            list.getClass();
            list.add(m27Var);
            return;
        }
        k27 k27Var = new k27(o27Var);
        u07 u07Var = new u07(o27Var, 0, 0, this.k.G(o27Var), k27Var, Bundle.EMPTY);
        vb6 l = this.j.l(u07Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(m27Var);
        this.i.put(o27Var, arrayList);
        l.b(new pv4((Object) l, (Object) new no3(this, o27Var, k27Var, u07Var), (byte) 0), new fg2(this, (byte) 4));
    }

    @Override // a17
    public final void k() {
        g0(1, new z17(this, (byte) 12), ((d17) this.p.b).c(), true);
    }

    public final void k0(final cx6 cx6Var, final boolean z, final boolean z2) {
        g0(31, new m27() { // from class: x17
            @Override // m27
            public final void a(u07 u07Var) {
                n27 n27Var = n27.this;
                tga o = n27Var.j.o(u07Var, js5.u(cx6Var), -1, -9223372036854775807L);
                f54 f54Var = new f54();
                f54Var.d = n27Var;
                f54Var.c = u07Var;
                f54Var.a = z;
                f54Var.b = z2;
                o.b(new pv4(o, f54Var, (byte) 0), new fg2(n27Var, (byte) 4));
            }
        }, ((d17) this.p.b).c(), false);
    }

    public final boolean l0() {
        v17 v17Var = this.j;
        v17Var.t();
        return this.A.a(17) && v17Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        hic.X(this.j.l, runnable);
    }

    @Override // a17
    public final void n() {
        g0(1, new z17(this, (byte) 6), ((d17) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        v17 v17Var = this.j;
        n17 n17Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((d17) n17Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", v17Var.b);
                intent.setComponent(componentName);
                ((d17) n17Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(v17Var.f, 0, intent, B));
            }
        }
        hk hkVar = this.q;
        if (hkVar != null) {
            v17Var.f.unregisterReceiver(hkVar);
        }
        ik ikVar = this.o;
        if (ikVar != null && !ikVar.f.getAndSet(true)) {
            ikVar.c.execute(new gk(ikVar, (byte) 0));
        }
        d17 d17Var = (d17) n17Var.b;
        MediaSession mediaSession = d17Var.a;
        d17Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                bmd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        d17Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ik ikVar;
        int i;
        js5 js5Var = this.y;
        vea veaVar = this.z;
        fl8 fl8Var = this.A;
        String str = ro2.h;
        gs5 gs5Var = new gs5(4);
        for (int i2 = 0; i2 < js5Var.size(); i2++) {
            ro2 ro2Var = (ro2) js5Var.get(i2);
            uea ueaVar = ro2Var.a;
            if ((ueaVar == null || !veaVar.a.contains(ueaVar)) && ((i = ro2Var.b) == -1 || !fl8Var.a(i))) {
                if (ro2Var.f) {
                    ro2Var = new ro2(ro2Var.a, ro2Var.b, ro2Var.c, new Bundle(ro2Var.d), false, ro2Var.e, ro2Var.g);
                }
                gs5Var.c(ro2Var);
            } else {
                gs5Var.c(ro2Var);
            }
        }
        this.x = ro2.f(gs5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((ikVar = this.o) != null && ikVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !ro2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !ro2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || ro2.b(2, this.x)) ? false : true);
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        }
    }

    public final void p0() {
        Bundle bundle = this.w;
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        o0();
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z && bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z2) {
            return;
        }
        ((d17) this.p.b).a.setExtras(bundle);
    }

    @Override // a17
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(ul8 ul8Var) {
        m0(new h27(this, ul8Var, (byte) 1));
    }

    @Override // a17
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // a17
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // a17
    public final void w() {
        g0(2, new z17(this, (byte) 7), ((d17) this.p.b).c(), true);
    }

    @Override // a17
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
