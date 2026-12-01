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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class t17 extends g07 {
    public static final int B;
    public pk8 A;
    public final u07 g;
    public final os h;
    public final os i;
    public final b17 j;
    public final vr9 k;
    public final k70 l;
    public final d1 m;
    public final boolean n;
    public final ak o;
    public final t07 p;
    public final zj q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public k70 u;
    public byte v;
    public final Bundle w;
    public or5 x;
    public or5 y;
    public gea z;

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
    public t17(b17 b17Var, Uri uri, Handler handler, Bundle bundle, de9 de9Var, de9 de9Var2, gea geaVar, pk8 pk8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        t07 t07Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = b17Var;
        boolean z2 = true;
        this.s = true;
        this.x = de9Var;
        this.y = de9Var2;
        this.z = geaVar;
        this.A = pk8Var;
        this.w = new Bundle(bundle2);
        this.h = new os(0);
        this.i = new os(0);
        Context context = b17Var.f;
        this.k = vr9.A(context);
        this.l = new k70(this);
        u07 u07Var = new u07(b17Var);
        this.g = u07Var;
        this.t = 300000;
        this.m = new d1(b17Var.l.getLooper(), u07Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = mhc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!de9Var2.isEmpty()) {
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
                            bld.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        String str4 = mhc.a;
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", b17Var.i});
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
                    t07Var = new t07(context, str, componentName2, pendingIntent, bundle3);
                    this.p = t07Var;
                    if (i >= 31 && componentName != null) {
                        hy.B(t07Var, componentName);
                    }
                    t07Var.R(this, handler);
                    this.o = z ? new ak(context, new c17(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!de9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", b17Var.i});
        if (i >= 31) {
        }
        t07Var = new t07(context, str, componentName2, pendingIntent, bundle3);
        this.p = t07Var;
        if (i >= 31) {
            hy.B(t07Var, componentName);
        }
        t07Var.R(this, handler);
        this.o = z ? new ak(context, new c17(this, (byte) 0)) : null;
    }

    public static iw6 e0(String str, Uri uri, String str2, Bundle bundle) {
        vv6 vv6Var = new vv6();
        if (str == null) {
            str = "";
        }
        vv6Var.a = str;
        un3 un3Var = new un3((byte) 17, false);
        un3Var.b = uri;
        un3Var.c = str2;
        un3Var.d = bundle;
        vv6Var.i = new ew6(un3Var);
        return vv6Var.a();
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

    @Override // g07
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // g07
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // g07
    public final void E(qv6 qv6Var) {
        if (qv6Var == null) {
            return;
        }
        g0(20, new k17(this, qv6Var, (byte) 1), ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void F() {
        g0(11, new f17(this, (byte) 4), ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void G(long j) {
        g0(5, new e17(this, j, (byte) 1), ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new s17() { // from class: o17
            @Override // s17
            public final void a(a07 a07Var) {
                b17 b17Var = t17.this.j;
                b17Var.t();
                b17Var.t.e(f);
            }
        }, ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void K(m79 m79Var) {
        L(m79Var);
    }

    @Override // g07
    public final void L(m79 m79Var) {
        k79 c = p56.c(m79Var);
        if (c != null) {
            h0(null, 40010, new f17(this, c), ((j07) this.p.b).c());
            return;
        }
        bld.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + m79Var);
    }

    @Override // g07
    public final void M(int i) {
        g0(15, new h17(this, i, (byte) 0), ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void P(int i) {
        g0(14, new h17(this, i, (byte) 1), ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void S() {
        b17 b17Var = this.j;
        b17Var.t();
        boolean m0 = b17Var.t.m0(9);
        t07 t07Var = this.p;
        if (m0) {
            g0(9, new f17(this, (byte) 10), ((j07) t07Var.b).c(), true);
        } else {
            g0(8, new f17(this, (byte) 11), ((j07) t07Var.b).c(), true);
        }
    }

    @Override // g07
    public final void V() {
        b17 b17Var = this.j;
        b17Var.t();
        boolean m0 = b17Var.t.m0(7);
        t07 t07Var = this.p;
        if (m0) {
            g0(7, new f17(this, (byte) 2), ((j07) t07Var.b).c(), true);
        } else {
            g0(6, new f17(this, (byte) 3), ((j07) t07Var.b).c(), true);
        }
    }

    @Override // g07
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new e17(this, j, (byte) 0), ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void b0() {
        g0(3, new f17(this, (byte) 8), ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void c(qv6 qv6Var) {
        if (qv6Var != null) {
            g0(20, new g17(this, qv6Var, -1), ((j07) this.p.b).c(), false);
        }
    }

    @Override // g07
    public final void d(qv6 qv6Var, int i) {
        if (qv6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new g17(this, qv6Var, i), ((j07) this.p.b).c(), false);
            }
        }
    }

    @Override // g07
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final fea feaVar = new fea(str, Bundle.EMPTY);
            h0(feaVar, 0, new s17(feaVar, bundle, resultReceiver) { // from class: i17
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // s17
                public final void a(a07 a07Var) {
                    b17 b17Var = t17.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    cr5 m = b17Var.m(a07Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new sq6(m, resultReceiver2, (byte) 13), sp3.a);
                    }
                }
            }, ((j07) this.p.b).c());
            return;
        }
        ifa ifaVar = this.j.j;
        ifaVar.getClass();
        Bundle bundle2 = new Bundle();
        jfa jfaVar = ifaVar.a;
        bundle2.putInt(ifa.b, 0);
        String str2 = ifa.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(jfa.f, jfaVar.a);
        bundle3.putInt(jfa.g, 0);
        bundle3.putInt(jfa.h, 1011001300);
        bundle3.putString(jfa.i, jfaVar.b);
        bundle3.putString(jfa.j, "");
        bundle3.putBinder(jfa.l, jfaVar.c);
        bundle3.putParcelable(jfa.k, null);
        bundle3.putBundle(jfa.m, jfaVar.d);
        bundle3.putInt(jfa.n, 10);
        MediaSession.Token token = jfaVar.e;
        if (token != null) {
            bundle3.putParcelable(jfa.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ik8 f0(el8 el8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        k74 U = el8Var.U();
        boolean z = el8Var.m0(16) && !el8Var.P0();
        boolean z2 = U != null || mhc.d0(el8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = p56.a;
            if (el8Var.U() != null) {
                i = 7;
            } else {
                int h = el8Var.h();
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
                        te6.i(nm9.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        pk8 a = mze.a(this.A, el8Var.q());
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
        ik8 ik8Var = obj;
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
        if (el8Var.m0(17)) {
            int l0 = el8Var.l0();
            int i8 = p56.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = el8Var.i().a;
        float f2 = (el8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        iw6 S0 = el8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = el8Var.k();
            j6 = el8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            eo2 eo2Var = (eo2) this.x.get(i9);
            fea feaVar = eo2Var.a;
            Bundle bundle2 = eo2Var.d;
            if (feaVar != null) {
                Bundle bundle3 = feaVar.c;
                String str3 = feaVar.b;
                if (eo2Var.f && feaVar.a == 0) {
                    gea geaVar = this.z;
                    if ((feaVar != null && geaVar.a.contains(feaVar)) || (((i5 = eo2Var.b) != -1 && a.a(i5)) || eo2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            te6.i("You must specify an action to build a CustomAction");
                            return ik8Var;
                        }
                        te6.i("You must specify a name to build a CustomAction");
                        return ik8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = p56.a;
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
            str = ik8Var;
            i3 = 0;
        }
        return new ik8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // g07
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
        fea feaVar = new fea(str, bundle);
        boolean i = eo2.i(str);
        t07 t07Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(feaVar, 0, new f17(this, feaVar, bundle), ((j07) t07Var.b).c());
            return;
        }
        try {
            eo2 c = eo2.c(feaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                bld.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            fea feaVar2 = c.a;
            if (feaVar2 != null) {
                y1f.p(feaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new f17(this, (k79) obj), ((j07) t07Var.b).c());
                return;
            }
            b17 b17Var = this.j;
            b17Var.t();
            el8 el8Var = b17Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!el8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new f17(this, (byte) 6), ((j07) t07Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new k17(this, c, objArr == true ? 1 : 0), ((j07) t07Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((iw6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            bld.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(feaVar.b), e);
        }
    }

    public final void g0(int i, s17 s17Var, u17 u17Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (u17Var != null) {
            m0(new kl3(this, u17Var, i, s17Var, z));
            return;
        }
        bld.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // g07
    public final void h() {
        g0(12, new f17(this, (byte) 5), ((j07) this.p.b).c(), true);
    }

    public final void h0(final fea feaVar, final int i, final s17 s17Var, final u17 u17Var) {
        if (u17Var != null) {
            m0(new Runnable() { // from class: j17
                @Override // java.lang.Runnable
                public final void run() {
                    final t17 t17Var = t17.this;
                    final fea feaVar2 = feaVar;
                    final char c = i;
                    final s17 s17Var2 = s17Var;
                    t17Var.j0(u17Var, new s17() { // from class: m17
                        @Override // s17
                        public final void a(a07 a07Var) {
                            s17 s17Var3 = s17Var2;
                            u07 u07Var = t17.this.g;
                            fea feaVar3 = feaVar2;
                            if (feaVar3 != null) {
                                if (!u07Var.d0(a07Var, feaVar3)) {
                                    return;
                                }
                            } else if (!u07Var.c0(a07Var, c)) {
                                return;
                            }
                            try {
                                s17Var3.a(a07Var);
                            } catch (RemoteException e) {
                                bld.g("MediaSessionLegacyStub", "Exception in " + a07Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = feaVar;
        if (feaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        bld.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // g07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        u17 c = ((j07) this.p.b).c();
        c.getClass();
        a07 a07Var = new a07(c, 0, 0, false, null, Bundle.EMPTY);
        b17 b17Var = this.j;
        t17 t17Var = b17Var.h;
        Context context = b17Var.f;
        y07 y07Var = b17Var.d;
        KeyEvent a = vne.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            b17Var.t();
            b17Var.e.getClass();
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
            ok6 ok6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                ok6 ok6Var2 = y07Var.a;
                if (ok6Var2 != null) {
                    y07Var.removeCallbacks(ok6Var2);
                    ok6 ok6Var3 = y07Var.a;
                    y07Var.a = null;
                    ok6Var = ok6Var3;
                }
                if (ok6Var != null) {
                    mhc.X(y07Var, ok6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                ok6 ok6Var4 = y07Var.a;
                if (ok6Var4 != null) {
                    y07Var.removeCallbacks(ok6Var4);
                    ok6 ok6Var5 = y07Var.a;
                    y07Var.a = null;
                    ok6Var = ok6Var5;
                }
                if (ok6Var != null) {
                    mhc.X(y07Var, ok6Var);
                }
            } else {
                ok6 ok6Var6 = y07Var.a;
                if (ok6Var6 == null) {
                    ok6 ok6Var7 = new ok6((Object) y07Var, (Object) a07Var, (Object) a, (byte) 10);
                    y07Var.a = ok6Var7;
                    y07Var.postDelayed(ok6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (ok6Var6 != null) {
                    y07Var.removeCallbacks(ok6Var6);
                    y07Var.a = null;
                }
                z = true;
                if (!b17Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || b17Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    t17Var.S();
                    return true;
                }
            }
            z = false;
            if (!b17Var.x) {
            }
        }
        return false;
    }

    public final void j0(u17 u17Var, s17 s17Var) {
        if (this.j.i()) {
            return;
        }
        if (!((j07) this.p.b).a.isActive()) {
            bld.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + u17Var.a.b);
            return;
        }
        a07 O = this.g.O(u17Var);
        if (O != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, O);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, O), j);
            try {
                s17Var.a(O);
                return;
            } catch (RemoteException e) {
                bld.g("MediaSessionLegacyStub", "Exception in " + O, e);
                return;
            }
        }
        if (this.h.containsKey(u17Var)) {
            List list = (List) this.i.get(u17Var);
            list.getClass();
            list.add(s17Var);
            return;
        }
        q17 q17Var = new q17(u17Var);
        a07 a07Var = new a07(u17Var, 0, 0, this.k.B(u17Var), q17Var, Bundle.EMPTY);
        bb6 l = this.j.l(a07Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(s17Var);
        this.i.put(u17Var, arrayList);
        l.b(new vu4((Object) l, (Object) new un3(this, u17Var, q17Var, a07Var), (byte) 0), new sf2(this, (byte) 4));
    }

    @Override // g07
    public final void k() {
        g0(1, new f17(this, (byte) 12), ((j07) this.p.b).c(), true);
    }

    public final void k0(final iw6 iw6Var, final boolean z, final boolean z2) {
        g0(31, new s17() { // from class: d17
            @Override // s17
            public final void a(a07 a07Var) {
                t17 t17Var = t17.this;
                ega o = t17Var.j.o(a07Var, or5.u(iw6Var), -1, -9223372036854775807L);
                k44 k44Var = new k44();
                k44Var.d = t17Var;
                k44Var.c = a07Var;
                k44Var.a = z;
                k44Var.b = z2;
                o.b(new vu4(o, k44Var, (byte) 0), new sf2(t17Var, (byte) 4));
            }
        }, ((j07) this.p.b).c(), false);
    }

    public final boolean l0() {
        b17 b17Var = this.j;
        b17Var.t();
        return this.A.a(17) && b17Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        mhc.X(this.j.l, runnable);
    }

    @Override // g07
    public final void n() {
        g0(1, new f17(this, (byte) 6), ((j07) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        b17 b17Var = this.j;
        t07 t07Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((j07) t07Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", b17Var.b);
                intent.setComponent(componentName);
                ((j07) t07Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(b17Var.f, 0, intent, B));
            }
        }
        zj zjVar = this.q;
        if (zjVar != null) {
            b17Var.f.unregisterReceiver(zjVar);
        }
        ak akVar = this.o;
        if (akVar != null && !akVar.f.getAndSet(true)) {
            akVar.c.execute(new yj(akVar, (byte) 0));
        }
        j07 j07Var = (j07) t07Var.b;
        MediaSession mediaSession = j07Var.a;
        j07Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                bld.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        j07Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ak akVar;
        int i;
        or5 or5Var = this.y;
        gea geaVar = this.z;
        pk8 pk8Var = this.A;
        String str = eo2.h;
        lr5 lr5Var = new lr5(4);
        for (int i2 = 0; i2 < or5Var.size(); i2++) {
            eo2 eo2Var = (eo2) or5Var.get(i2);
            fea feaVar = eo2Var.a;
            if ((feaVar == null || !geaVar.a.contains(feaVar)) && ((i = eo2Var.b) == -1 || !pk8Var.a(i))) {
                if (eo2Var.f) {
                    eo2Var = new eo2(eo2Var.a, eo2Var.b, eo2Var.c, new Bundle(eo2Var.d), false, eo2Var.e, eo2Var.g);
                }
                lr5Var.c(eo2Var);
            } else {
                lr5Var.c(eo2Var);
            }
        }
        this.x = eo2.f(lr5Var.f());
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
        ((j07) this.p.b).a.setExtras(bundle);
    }

    @Override // g07
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(el8 el8Var) {
        m0(new n17(this, el8Var, (byte) 1));
    }

    @Override // g07
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // g07
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // g07
    public final void w() {
        g0(2, new f17(this, (byte) 7), ((j07) this.p.b).c(), true);
    }

    @Override // g07
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
