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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m27 extends z07 {
    public static final int B;
    public el8 A;
    public final n17 g;
    public final bt h;
    public final bt i;
    public final u17 j;
    public final ks9 k;
    public final x70 l;
    public final d1 m;
    public final boolean n;
    public final ik o;
    public final m17 p;
    public final hk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public x70 u;
    public byte v;
    public final Bundle w;
    public is5 x;
    public is5 y;
    public uea z;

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
    public m27(u17 u17Var, Uri uri, Handler handler, Bundle bundle, se9 se9Var, se9 se9Var2, uea ueaVar, el8 el8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        m17 m17Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = u17Var;
        boolean z2 = true;
        this.s = true;
        this.x = se9Var;
        this.y = se9Var2;
        this.z = ueaVar;
        this.A = el8Var;
        this.w = new Bundle(bundle2);
        this.h = new bt(0);
        this.i = new bt(0);
        Context context = u17Var.f;
        this.k = ks9.F(context);
        this.l = new x70(this);
        n17 n17Var = new n17(u17Var);
        this.g = n17Var;
        this.t = 300000;
        this.m = new d1(u17Var.l.getLooper(), n17Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = gic.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!se9Var2.isEmpty()) {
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
                            amd.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        String str4 = gic.a;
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", u17Var.i});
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
                    m17Var = new m17(context, str, componentName2, pendingIntent, bundle3);
                    this.p = m17Var;
                    if (i >= 31 && componentName != null) {
                        uy.B(m17Var, componentName);
                    }
                    m17Var.Q(this, handler);
                    this.o = z ? new ik(context, new v17(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!se9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", u17Var.i});
        if (i >= 31) {
        }
        m17Var = new m17(context, str, componentName2, pendingIntent, bundle3);
        this.p = m17Var;
        if (i >= 31) {
            uy.B(m17Var, componentName);
        }
        m17Var.Q(this, handler);
        this.o = z ? new ik(context, new v17(this, (byte) 0)) : null;
    }

    public static bx6 e0(String str, Uri uri, String str2, Bundle bundle) {
        ow6 ow6Var = new ow6();
        if (str == null) {
            str = "";
        }
        ow6Var.a = str;
        no3 no3Var = new no3((byte) 17, false);
        no3Var.b = uri;
        no3Var.c = str2;
        no3Var.d = bundle;
        ow6Var.i = new xw6(no3Var);
        return ow6Var.a();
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

    @Override // z07
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // z07
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // z07
    public final void E(jw6 jw6Var) {
        if (jw6Var == null) {
            return;
        }
        g0(20, new d27(this, jw6Var, (byte) 1), ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void F() {
        g0(11, new y17(this, (byte) 4), ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void G(long j) {
        g0(5, new x17(this, j, (byte) 1), ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new l27() { // from class: h27
            @Override // l27
            public final void a(t07 t07Var) {
                u17 u17Var = m27.this.j;
                u17Var.t();
                u17Var.t.e(f);
            }
        }, ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void K(d89 d89Var) {
        L(d89Var);
    }

    @Override // z07
    public final void L(d89 d89Var) {
        b89 c = j66.c(d89Var);
        if (c != null) {
            h0(null, 40010, new y17(this, c), ((c17) this.p.b).c());
            return;
        }
        amd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + d89Var);
    }

    @Override // z07
    public final void M(int i) {
        g0(15, new a27(this, i, (byte) 0), ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void P(int i) {
        g0(14, new a27(this, i, (byte) 1), ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void S() {
        u17 u17Var = this.j;
        u17Var.t();
        boolean m0 = u17Var.t.m0(9);
        m17 m17Var = this.p;
        if (m0) {
            g0(9, new y17(this, (byte) 10), ((c17) m17Var.b).c(), true);
        } else {
            g0(8, new y17(this, (byte) 11), ((c17) m17Var.b).c(), true);
        }
    }

    @Override // z07
    public final void V() {
        u17 u17Var = this.j;
        u17Var.t();
        boolean m0 = u17Var.t.m0(7);
        m17 m17Var = this.p;
        if (m0) {
            g0(7, new y17(this, (byte) 2), ((c17) m17Var.b).c(), true);
        } else {
            g0(6, new y17(this, (byte) 3), ((c17) m17Var.b).c(), true);
        }
    }

    @Override // z07
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new x17(this, j, (byte) 0), ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void b0() {
        g0(3, new y17(this, (byte) 8), ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void c(jw6 jw6Var) {
        if (jw6Var != null) {
            g0(20, new z17(this, jw6Var, -1), ((c17) this.p.b).c(), false);
        }
    }

    @Override // z07
    public final void d(jw6 jw6Var, int i) {
        if (jw6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new z17(this, jw6Var, i), ((c17) this.p.b).c(), false);
            }
        }
    }

    @Override // z07
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final tea teaVar = new tea(str, Bundle.EMPTY);
            h0(teaVar, 0, new l27(teaVar, bundle, resultReceiver) { // from class: b27
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // l27
                public final void a(t07 t07Var) {
                    u17 u17Var = m27.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    wr5 m = u17Var.m(t07Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new lr6(m, resultReceiver2, (byte) 13), nq3.a);
                    }
                }
            }, ((c17) this.p.b).c());
            return;
        }
        wfa wfaVar = this.j.j;
        wfaVar.getClass();
        Bundle bundle2 = new Bundle();
        xfa xfaVar = wfaVar.a;
        bundle2.putInt(wfa.b, 0);
        String str2 = wfa.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(xfa.f, xfaVar.a);
        bundle3.putInt(xfa.g, 0);
        bundle3.putInt(xfa.h, 1011001300);
        bundle3.putString(xfa.i, xfaVar.b);
        bundle3.putString(xfa.j, "");
        bundle3.putBinder(xfa.l, xfaVar.c);
        bundle3.putParcelable(xfa.k, null);
        bundle3.putBundle(xfa.m, xfaVar.d);
        bundle3.putInt(xfa.n, 10);
        MediaSession.Token token = xfaVar.e;
        if (token != null) {
            bundle3.putParcelable(xfa.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final xk8 f0(tl8 tl8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        f84 U = tl8Var.U();
        boolean z = tl8Var.m0(16) && !tl8Var.P0();
        boolean z2 = U != null || gic.d0(tl8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = j66.a;
            if (tl8Var.U() != null) {
                i = 7;
            } else {
                int h = tl8Var.h();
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
                        nf6.i(cn9.k(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        el8 a = j0f.a(this.A, tl8Var.q());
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
        xk8 xk8Var = obj;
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
        if (tl8Var.m0(17)) {
            int l0 = tl8Var.l0();
            int i8 = j66.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = tl8Var.i().a;
        float f2 = (tl8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        bx6 S0 = tl8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = tl8Var.k();
            j6 = tl8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            ro2 ro2Var = (ro2) this.x.get(i9);
            tea teaVar = ro2Var.a;
            Bundle bundle2 = ro2Var.d;
            if (teaVar != null) {
                Bundle bundle3 = teaVar.c;
                String str3 = teaVar.b;
                if (ro2Var.f && teaVar.a == 0) {
                    uea ueaVar = this.z;
                    if ((teaVar != null && ueaVar.a.contains(teaVar)) || (((i5 = ro2Var.b) != -1 && a.a(i5)) || ro2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            nf6.i("You must specify an action to build a CustomAction");
                            return xk8Var;
                        }
                        nf6.i("You must specify a name to build a CustomAction");
                        return xk8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = j66.a;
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
            str = xk8Var;
            i3 = 0;
        }
        return new xk8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // z07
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
        tea teaVar = new tea(str, bundle);
        boolean i = ro2.i(str);
        m17 m17Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(teaVar, 0, new y17(this, teaVar, bundle), ((c17) m17Var.b).c());
            return;
        }
        try {
            ro2 c = ro2.c(teaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                amd.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            tea teaVar2 = c.a;
            if (teaVar2 != null) {
                v2f.p(teaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new y17(this, (b89) obj), ((c17) m17Var.b).c());
                return;
            }
            u17 u17Var = this.j;
            u17Var.t();
            tl8 tl8Var = u17Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!tl8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new y17(this, (byte) 6), ((c17) m17Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new d27(this, c, objArr == true ? 1 : 0), ((c17) m17Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((bx6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            amd.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(teaVar.b), e);
        }
    }

    public final void g0(int i, l27 l27Var, n27 n27Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (n27Var != null) {
            m0(new dm3(this, n27Var, i, l27Var, z));
            return;
        }
        amd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // z07
    public final void h() {
        g0(12, new y17(this, (byte) 5), ((c17) this.p.b).c(), true);
    }

    public final void h0(final tea teaVar, final int i, final l27 l27Var, final n27 n27Var) {
        if (n27Var != null) {
            m0(new Runnable() { // from class: c27
                @Override // java.lang.Runnable
                public final void run() {
                    final m27 m27Var = m27.this;
                    final tea teaVar2 = teaVar;
                    final char c = i;
                    final l27 l27Var2 = l27Var;
                    m27Var.j0(n27Var, new l27() { // from class: f27
                        @Override // l27
                        public final void a(t07 t07Var) {
                            l27 l27Var3 = l27Var2;
                            n17 n17Var = m27.this.g;
                            tea teaVar3 = teaVar2;
                            if (teaVar3 != null) {
                                if (!n17Var.d0(t07Var, teaVar3)) {
                                    return;
                                }
                            } else if (!n17Var.c0(t07Var, c)) {
                                return;
                            }
                            try {
                                l27Var3.a(t07Var);
                            } catch (RemoteException e) {
                                amd.g("MediaSessionLegacyStub", "Exception in " + t07Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = teaVar;
        if (teaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        amd.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // z07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        n27 c = ((c17) this.p.b).c();
        c.getClass();
        t07 t07Var = new t07(c, 0, 0, false, null, Bundle.EMPTY);
        u17 u17Var = this.j;
        m27 m27Var = u17Var.h;
        Context context = u17Var.f;
        r17 r17Var = u17Var.d;
        KeyEvent a = toe.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            u17Var.t();
            u17Var.e.getClass();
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
            il6 il6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                il6 il6Var2 = r17Var.a;
                if (il6Var2 != null) {
                    r17Var.removeCallbacks(il6Var2);
                    il6 il6Var3 = r17Var.a;
                    r17Var.a = null;
                    il6Var = il6Var3;
                }
                if (il6Var != null) {
                    gic.X(r17Var, il6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                il6 il6Var4 = r17Var.a;
                if (il6Var4 != null) {
                    r17Var.removeCallbacks(il6Var4);
                    il6 il6Var5 = r17Var.a;
                    r17Var.a = null;
                    il6Var = il6Var5;
                }
                if (il6Var != null) {
                    gic.X(r17Var, il6Var);
                }
            } else {
                il6 il6Var6 = r17Var.a;
                if (il6Var6 == null) {
                    il6 il6Var7 = new il6((Object) r17Var, (Object) t07Var, (Object) a, (byte) 10);
                    r17Var.a = il6Var7;
                    r17Var.postDelayed(il6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (il6Var6 != null) {
                    r17Var.removeCallbacks(il6Var6);
                    r17Var.a = null;
                }
                z = true;
                if (!u17Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || u17Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    m27Var.S();
                    return true;
                }
            }
            z = false;
            if (!u17Var.x) {
            }
        }
        return false;
    }

    public final void j0(n27 n27Var, l27 l27Var) {
        if (this.j.i()) {
            return;
        }
        if (!((c17) this.p.b).a.isActive()) {
            amd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + n27Var.a.b);
            return;
        }
        t07 N = this.g.N(n27Var);
        if (N != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, N);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, N), j);
            try {
                l27Var.a(N);
                return;
            } catch (RemoteException e) {
                amd.g("MediaSessionLegacyStub", "Exception in " + N, e);
                return;
            }
        }
        if (this.h.containsKey(n27Var)) {
            List list = (List) this.i.get(n27Var);
            list.getClass();
            list.add(l27Var);
            return;
        }
        j27 j27Var = new j27(n27Var);
        t07 t07Var = new t07(n27Var, 0, 0, this.k.G(n27Var), j27Var, Bundle.EMPTY);
        ub6 l = this.j.l(t07Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(l27Var);
        this.i.put(n27Var, arrayList);
        l.b(new ov4((Object) l, (Object) new no3(this, n27Var, j27Var, t07Var), (byte) 0), new fg2(this, (byte) 4));
    }

    @Override // z07
    public final void k() {
        g0(1, new y17(this, (byte) 12), ((c17) this.p.b).c(), true);
    }

    public final void k0(final bx6 bx6Var, final boolean z, final boolean z2) {
        g0(31, new l27() { // from class: w17
            @Override // l27
            public final void a(t07 t07Var) {
                m27 m27Var = m27.this;
                sga o = m27Var.j.o(t07Var, is5.u(bx6Var), -1, -9223372036854775807L);
                f54 f54Var = new f54();
                f54Var.d = m27Var;
                f54Var.c = t07Var;
                f54Var.a = z;
                f54Var.b = z2;
                o.b(new ov4(o, f54Var, (byte) 0), new fg2(m27Var, (byte) 4));
            }
        }, ((c17) this.p.b).c(), false);
    }

    public final boolean l0() {
        u17 u17Var = this.j;
        u17Var.t();
        return this.A.a(17) && u17Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        gic.X(this.j.l, runnable);
    }

    @Override // z07
    public final void n() {
        g0(1, new y17(this, (byte) 6), ((c17) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        u17 u17Var = this.j;
        m17 m17Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((c17) m17Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", u17Var.b);
                intent.setComponent(componentName);
                ((c17) m17Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(u17Var.f, 0, intent, B));
            }
        }
        hk hkVar = this.q;
        if (hkVar != null) {
            u17Var.f.unregisterReceiver(hkVar);
        }
        ik ikVar = this.o;
        if (ikVar != null && !ikVar.f.getAndSet(true)) {
            ikVar.c.execute(new gk(ikVar, (byte) 0));
        }
        c17 c17Var = (c17) m17Var.b;
        MediaSession mediaSession = c17Var.a;
        c17Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                amd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        c17Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ik ikVar;
        int i;
        is5 is5Var = this.y;
        uea ueaVar = this.z;
        el8 el8Var = this.A;
        String str = ro2.h;
        fs5 fs5Var = new fs5(4);
        for (int i2 = 0; i2 < is5Var.size(); i2++) {
            ro2 ro2Var = (ro2) is5Var.get(i2);
            tea teaVar = ro2Var.a;
            if ((teaVar == null || !ueaVar.a.contains(teaVar)) && ((i = ro2Var.b) == -1 || !el8Var.a(i))) {
                if (ro2Var.f) {
                    ro2Var = new ro2(ro2Var.a, ro2Var.b, ro2Var.c, new Bundle(ro2Var.d), false, ro2Var.e, ro2Var.g);
                }
                fs5Var.c(ro2Var);
            } else {
                fs5Var.c(ro2Var);
            }
        }
        this.x = ro2.f(fs5Var.f());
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
        ((c17) this.p.b).a.setExtras(bundle);
    }

    @Override // z07
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(tl8 tl8Var) {
        m0(new g27(this, tl8Var, (byte) 1));
    }

    @Override // z07
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // z07
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // z07
    public final void w() {
        g0(2, new y17(this, (byte) 7), ((c17) this.p.b).c(), true);
    }

    @Override // z07
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
