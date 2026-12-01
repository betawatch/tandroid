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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class u17 extends h07 {
    public static final int B;
    public nk8 A;
    public final v07 g;
    public final os h;
    public final os i;
    public final c17 j;
    public final tr9 k;
    public final k70 l;
    public final d1 m;
    public final boolean n;
    public final ak o;
    public final u07 p;
    public final zj q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public k70 u;
    public byte v;
    public final Bundle w;
    public pr5 x;
    public pr5 y;
    public fea z;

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
    public u17(c17 c17Var, Uri uri, Handler handler, Bundle bundle, ce9 ce9Var, ce9 ce9Var2, fea feaVar, nk8 nk8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        u07 u07Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = c17Var;
        boolean z2 = true;
        this.s = true;
        this.x = ce9Var;
        this.y = ce9Var2;
        this.z = feaVar;
        this.A = nk8Var;
        this.w = new Bundle(bundle2);
        this.h = new os(0);
        this.i = new os(0);
        Context context = c17Var.f;
        this.k = tr9.A(context);
        this.l = new k70(this);
        v07 v07Var = new v07(c17Var);
        this.g = v07Var;
        this.t = 300000;
        this.m = new d1(c17Var.l.getLooper(), v07Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = jhc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!ce9Var2.isEmpty()) {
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
                            ald.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        zj zjVar = new zj(this, (byte) 9);
                        this.q = zjVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = jhc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(zjVar, intentFilter);
                        } else {
                            context.registerReceiver(zjVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", c17Var.i});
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
                    u07Var = new u07(context, str, componentName2, pendingIntent, bundle3);
                    this.p = u07Var;
                    if (i >= 31 && componentName != null) {
                        hy.B(u07Var, componentName);
                    }
                    u07Var.R(this, handler);
                    this.o = z ? new ak(context, new d17(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!ce9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", c17Var.i});
        if (i >= 31) {
        }
        u07Var = new u07(context, str, componentName2, pendingIntent, bundle3);
        this.p = u07Var;
        if (i >= 31) {
            hy.B(u07Var, componentName);
        }
        u07Var.R(this, handler);
        this.o = z ? new ak(context, new d17(this, (byte) 0)) : null;
    }

    public static jw6 e0(String str, Uri uri, String str2, Bundle bundle) {
        wv6 wv6Var = new wv6();
        if (str == null) {
            str = "";
        }
        wv6Var.a = str;
        vn3 vn3Var = new vn3((byte) 17, false);
        vn3Var.b = uri;
        vn3Var.c = str2;
        vn3Var.d = bundle;
        wv6Var.i = new fw6(vn3Var);
        return wv6Var.a();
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

    @Override // h07
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // h07
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // h07
    public final void E(rv6 rv6Var) {
        if (rv6Var == null) {
            return;
        }
        g0(20, new l17(this, rv6Var, (byte) 1), ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void F() {
        g0(11, new g17(this, (byte) 4), ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void G(long j) {
        g0(5, new f17(this, j, (byte) 1), ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new t17() { // from class: p17
            @Override // t17
            public final void a(b07 b07Var) {
                c17 c17Var = u17.this.j;
                c17Var.t();
                c17Var.t.e(f);
            }
        }, ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void K(k79 k79Var) {
        L(k79Var);
    }

    @Override // h07
    public final void L(k79 k79Var) {
        i79 c = q56.c(k79Var);
        if (c != null) {
            h0(null, 40010, new g17(this, c), ((k07) this.p.b).c());
            return;
        }
        ald.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + k79Var);
    }

    @Override // h07
    public final void M(int i) {
        g0(15, new i17(this, i, (byte) 0), ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void P(int i) {
        g0(14, new i17(this, i, (byte) 1), ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void S() {
        c17 c17Var = this.j;
        c17Var.t();
        boolean m0 = c17Var.t.m0(9);
        u07 u07Var = this.p;
        if (m0) {
            g0(9, new g17(this, (byte) 10), ((k07) u07Var.b).c(), true);
        } else {
            g0(8, new g17(this, (byte) 11), ((k07) u07Var.b).c(), true);
        }
    }

    @Override // h07
    public final void V() {
        c17 c17Var = this.j;
        c17Var.t();
        boolean m0 = c17Var.t.m0(7);
        u07 u07Var = this.p;
        if (m0) {
            g0(7, new g17(this, (byte) 2), ((k07) u07Var.b).c(), true);
        } else {
            g0(6, new g17(this, (byte) 3), ((k07) u07Var.b).c(), true);
        }
    }

    @Override // h07
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new f17(this, j, (byte) 0), ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void b0() {
        g0(3, new g17(this, (byte) 8), ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void c(rv6 rv6Var) {
        if (rv6Var != null) {
            g0(20, new h17(this, rv6Var, -1), ((k07) this.p.b).c(), false);
        }
    }

    @Override // h07
    public final void d(rv6 rv6Var, int i) {
        if (rv6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new h17(this, rv6Var, i), ((k07) this.p.b).c(), false);
            }
        }
    }

    @Override // h07
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final eea eeaVar = new eea(str, Bundle.EMPTY);
            h0(eeaVar, 0, new t17(eeaVar, bundle, resultReceiver) { // from class: j17
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // t17
                public final void a(b07 b07Var) {
                    c17 c17Var = u17.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    dr5 m = c17Var.m(b07Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new tq6(m, resultReceiver2, (byte) 13), tp3.a);
                    }
                }
            }, ((k07) this.p.b).c());
            return;
        }
        hfa hfaVar = this.j.j;
        hfaVar.getClass();
        Bundle bundle2 = new Bundle();
        ifa ifaVar = hfaVar.a;
        bundle2.putInt(hfa.b, 0);
        String str2 = hfa.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(ifa.f, ifaVar.a);
        bundle3.putInt(ifa.g, 0);
        bundle3.putInt(ifa.h, 1011001300);
        bundle3.putString(ifa.i, ifaVar.b);
        bundle3.putString(ifa.j, "");
        bundle3.putBinder(ifa.l, ifaVar.c);
        bundle3.putParcelable(ifa.k, null);
        bundle3.putBundle(ifa.m, ifaVar.d);
        bundle3.putInt(ifa.n, 10);
        MediaSession.Token token = ifaVar.e;
        if (token != null) {
            bundle3.putParcelable(ifa.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final gk8 f0(cl8 cl8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        l74 U = cl8Var.U();
        boolean z = cl8Var.m0(16) && !cl8Var.P0();
        boolean z2 = U != null || jhc.d0(cl8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = q56.a;
            if (cl8Var.U() != null) {
                i = 7;
            } else {
                int h = cl8Var.h();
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
                        ue6.j(mm9.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        nk8 a = lze.a(this.A, cl8Var.q());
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
        gk8 gk8Var = obj;
        if (!this.y.isEmpty() && eo2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && eo2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (cl8Var.m0(17)) {
            int l0 = cl8Var.l0();
            int i8 = q56.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = cl8Var.i().a;
        float f2 = (cl8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        jw6 S0 = cl8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = cl8Var.k();
            j6 = cl8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            eo2 eo2Var = (eo2) this.x.get(i9);
            eea eeaVar = eo2Var.a;
            Bundle bundle2 = eo2Var.d;
            if (eeaVar != null) {
                Bundle bundle3 = eeaVar.c;
                String str3 = eeaVar.b;
                if (eo2Var.f && eeaVar.a == 0) {
                    fea feaVar = this.z;
                    if ((eeaVar != null && feaVar.a.contains(eeaVar)) || (((i5 = eo2Var.b) != -1 && a.a(i5)) || eo2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            ue6.j("You must specify an action to build a CustomAction");
                            return gk8Var;
                        }
                        ue6.j("You must specify a name to build a CustomAction");
                        return gk8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = q56.a;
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
            str = gk8Var;
            i3 = 0;
        }
        return new gk8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // h07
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
        eea eeaVar = new eea(str, bundle);
        boolean i = eo2.i(str);
        u07 u07Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(eeaVar, 0, new g17(this, eeaVar, bundle), ((k07) u07Var.b).c());
            return;
        }
        try {
            eo2 c = eo2.c(eeaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                ald.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            eea eeaVar2 = c.a;
            if (eeaVar2 != null) {
                x1f.p(eeaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new g17(this, (i79) obj), ((k07) u07Var.b).c());
                return;
            }
            c17 c17Var = this.j;
            c17Var.t();
            cl8 cl8Var = c17Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!cl8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new g17(this, (byte) 6), ((k07) u07Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new l17(this, c, objArr == true ? 1 : 0), ((k07) u07Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((jw6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            ald.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(eeaVar.b), e);
        }
    }

    public final void g0(int i, t17 t17Var, v17 v17Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (v17Var != null) {
            m0(new kl3(this, v17Var, i, t17Var, z));
            return;
        }
        ald.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // h07
    public final void h() {
        g0(12, new g17(this, (byte) 5), ((k07) this.p.b).c(), true);
    }

    public final void h0(final eea eeaVar, final int i, final t17 t17Var, final v17 v17Var) {
        if (v17Var != null) {
            m0(new Runnable() { // from class: k17
                @Override // java.lang.Runnable
                public final void run() {
                    final u17 u17Var = u17.this;
                    final eea eeaVar2 = eeaVar;
                    final char c = i;
                    final t17 t17Var2 = t17Var;
                    u17Var.j0(v17Var, new t17() { // from class: n17
                        @Override // t17
                        public final void a(b07 b07Var) {
                            t17 t17Var3 = t17Var2;
                            v07 v07Var = u17.this.g;
                            eea eeaVar3 = eeaVar2;
                            if (eeaVar3 != null) {
                                if (!v07Var.d0(b07Var, eeaVar3)) {
                                    return;
                                }
                            } else if (!v07Var.c0(b07Var, c)) {
                                return;
                            }
                            try {
                                t17Var3.a(b07Var);
                            } catch (RemoteException e) {
                                ald.g("MediaSessionLegacyStub", "Exception in " + b07Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = eeaVar;
        if (eeaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        ald.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // h07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        v17 c = ((k07) this.p.b).c();
        c.getClass();
        b07 b07Var = new b07(c, 0, 0, false, null, Bundle.EMPTY);
        c17 c17Var = this.j;
        u17 u17Var = c17Var.h;
        Context context = c17Var.f;
        z07 z07Var = c17Var.d;
        KeyEvent a = une.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            c17Var.t();
            c17Var.e.getClass();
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
            pk6 pk6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                pk6 pk6Var2 = z07Var.a;
                if (pk6Var2 != null) {
                    z07Var.removeCallbacks(pk6Var2);
                    pk6 pk6Var3 = z07Var.a;
                    z07Var.a = null;
                    pk6Var = pk6Var3;
                }
                if (pk6Var != null) {
                    jhc.X(z07Var, pk6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                pk6 pk6Var4 = z07Var.a;
                if (pk6Var4 != null) {
                    z07Var.removeCallbacks(pk6Var4);
                    pk6 pk6Var5 = z07Var.a;
                    z07Var.a = null;
                    pk6Var = pk6Var5;
                }
                if (pk6Var != null) {
                    jhc.X(z07Var, pk6Var);
                }
            } else {
                pk6 pk6Var6 = z07Var.a;
                if (pk6Var6 == null) {
                    pk6 pk6Var7 = new pk6((Object) z07Var, (Object) b07Var, (Object) a, (byte) 10);
                    z07Var.a = pk6Var7;
                    z07Var.postDelayed(pk6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (pk6Var6 != null) {
                    z07Var.removeCallbacks(pk6Var6);
                    z07Var.a = null;
                }
                z = true;
                if (!c17Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || c17Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    u17Var.S();
                    return true;
                }
            }
            z = false;
            if (!c17Var.x) {
            }
        }
        return false;
    }

    public final void j0(v17 v17Var, t17 t17Var) {
        if (this.j.i()) {
            return;
        }
        if (!((k07) this.p.b).a.isActive()) {
            ald.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + v17Var.a.b);
            return;
        }
        b07 O = this.g.O(v17Var);
        if (O != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, O);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, O), j);
            try {
                t17Var.a(O);
                return;
            } catch (RemoteException e) {
                ald.g("MediaSessionLegacyStub", "Exception in " + O, e);
                return;
            }
        }
        if (this.h.containsKey(v17Var)) {
            List list = (List) this.i.get(v17Var);
            list.getClass();
            list.add(t17Var);
            return;
        }
        r17 r17Var = new r17(v17Var);
        b07 b07Var = new b07(v17Var, 0, 0, this.k.B(v17Var), r17Var, Bundle.EMPTY);
        bb6 l = this.j.l(b07Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(t17Var);
        this.i.put(v17Var, arrayList);
        l.b(new wu4((Object) l, (Object) new vn3(this, v17Var, r17Var, b07Var), (byte) 0), new sf2(this, (byte) 4));
    }

    @Override // h07
    public final void k() {
        g0(1, new g17(this, (byte) 12), ((k07) this.p.b).c(), true);
    }

    public final void k0(final jw6 jw6Var, final boolean z, final boolean z2) {
        g0(31, new t17() { // from class: e17
            @Override // t17
            public final void a(b07 b07Var) {
                u17 u17Var = u17.this;
                dga o = u17Var.j.o(b07Var, pr5.u(jw6Var), -1, -9223372036854775807L);
                l44 l44Var = new l44();
                l44Var.d = u17Var;
                l44Var.c = b07Var;
                l44Var.a = z;
                l44Var.b = z2;
                o.b(new wu4(o, l44Var, (byte) 0), new sf2(u17Var, (byte) 4));
            }
        }, ((k07) this.p.b).c(), false);
    }

    public final boolean l0() {
        c17 c17Var = this.j;
        c17Var.t();
        return this.A.a(17) && c17Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        jhc.X(this.j.l, runnable);
    }

    @Override // h07
    public final void n() {
        g0(1, new g17(this, (byte) 6), ((k07) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        c17 c17Var = this.j;
        u07 u07Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((k07) u07Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", c17Var.b);
                intent.setComponent(componentName);
                ((k07) u07Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(c17Var.f, 0, intent, B));
            }
        }
        zj zjVar = this.q;
        if (zjVar != null) {
            c17Var.f.unregisterReceiver(zjVar);
        }
        ak akVar = this.o;
        if (akVar != null && !akVar.f.getAndSet(true)) {
            akVar.c.execute(new yj(akVar, (byte) 0));
        }
        k07 k07Var = (k07) u07Var.b;
        MediaSession mediaSession = k07Var.a;
        k07Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                ald.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        k07Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ak akVar;
        int i;
        pr5 pr5Var = this.y;
        fea feaVar = this.z;
        nk8 nk8Var = this.A;
        String str = eo2.h;
        mr5 mr5Var = new mr5(4);
        for (int i2 = 0; i2 < pr5Var.size(); i2++) {
            eo2 eo2Var = (eo2) pr5Var.get(i2);
            eea eeaVar = eo2Var.a;
            if ((eeaVar == null || !feaVar.a.contains(eeaVar)) && ((i = eo2Var.b) == -1 || !nk8Var.a(i))) {
                if (eo2Var.f) {
                    eo2Var = new eo2(eo2Var.a, eo2Var.b, eo2Var.c, new Bundle(eo2Var.d), false, eo2Var.e, eo2Var.g);
                }
                mr5Var.c(eo2Var);
            } else {
                mr5Var.c(eo2Var);
            }
        }
        this.x = eo2.f(mr5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((akVar = this.o) != null && akVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !eo2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !eo2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || eo2.b(2, this.x)) ? false : true);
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
        ((k07) this.p.b).a.setExtras(bundle);
    }

    @Override // h07
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(cl8 cl8Var) {
        m0(new o17(this, cl8Var, (byte) 1));
    }

    @Override // h07
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // h07
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // h07
    public final void w() {
        g0(2, new g17(this, (byte) 7), ((k07) this.p.b).c(), true);
    }

    @Override // h07
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
