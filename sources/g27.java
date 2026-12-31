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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g27 extends r07 {
    public static final int B;
    public jl8 A;
    public final oh2 g;
    public final cu h;
    public final cu i;
    public final n17 j;
    public final tq9 k;
    public final x80 l;
    public final c1 m;
    public final boolean n;
    public final jl o;
    public final e17 p;
    public final il q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public x80 u;
    public byte v;
    public final Bundle w;
    public vr5 x;
    public vr5 y;
    public ada z;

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
    public g27(n17 n17Var, Uri uri, Handler handler, Bundle bundle, wd9 wd9Var, wd9 wd9Var2, ada adaVar, jl8 jl8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        e17 e17Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = n17Var;
        boolean z2 = true;
        this.s = true;
        this.x = wd9Var;
        this.y = wd9Var2;
        this.z = adaVar;
        this.A = jl8Var;
        this.w = new Bundle(bundle2);
        this.h = new cu(0);
        this.i = new cu(0);
        Context context = n17Var.f;
        this.k = tq9.i0(context);
        this.l = new x80(this);
        oh2 oh2Var = new oh2(n17Var);
        this.g = oh2Var;
        this.t = 300000;
        this.m = new c1(n17Var.l.getLooper(), oh2Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = pjf.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!wd9Var2.isEmpty()) {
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
                            log.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        il ilVar = new il(this, (byte) 9);
                        this.q = ilVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = pjf.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(ilVar, intentFilter);
                        } else {
                            context.registerReceiver(ilVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", n17Var.i});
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
                    e17Var = new e17(context, str, componentName2, pendingIntent, bundle3);
                    this.p = e17Var;
                    if (i >= 31 && componentName != null) {
                        rz.C(e17Var, componentName);
                    }
                    e17Var.B(this, handler);
                    this.o = z ? new jl(context, new o17(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!wd9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", n17Var.i});
        if (i >= 31) {
        }
        e17Var = new e17(context, str, componentName2, pendingIntent, bundle3);
        this.p = e17Var;
        if (i >= 31) {
            rz.C(e17Var, componentName);
        }
        e17Var.B(this, handler);
        this.o = z ? new jl(context, new o17(this, (byte) 0)) : null;
    }

    public static ww6 e0(String str, Uri uri, String str2, Bundle bundle) {
        kw6 kw6Var = new kw6();
        if (str == null) {
            str = "";
        }
        kw6Var.b = str;
        oh2 oh2Var = new oh2((byte) 29, false);
        oh2Var.b = uri;
        oh2Var.c = str2;
        oh2Var.d = bundle;
        kw6Var.m = new tw6(oh2Var);
        return kw6Var.a();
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

    @Override // r07
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // r07
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // r07
    public final void E(fw6 fw6Var) {
        if (fw6Var == null) {
            return;
        }
        g0(20, new w17(this, fw6Var, (byte) 1), ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void F() {
        g0(11, new r17(this, (byte) 4), ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void G(long j) {
        g0(5, new q17(this, j, (byte) 1), ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new f27() { // from class: b27
            @Override // f27
            public final void a(l07 l07Var) {
                n17 n17Var = g27.this.j;
                n17Var.t();
                n17Var.t.c(f);
            }
        }, ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void K(u79 u79Var) {
        L(u79Var);
    }

    @Override // r07
    public final void L(u79 u79Var) {
        s79 c = b66.c(u79Var);
        if (c != null) {
            h0(null, 40010, new r17(this, c), ((u07) this.p.b).c());
            return;
        }
        log.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + u79Var);
    }

    @Override // r07
    public final void M(int i) {
        g0(15, new t17(this, i, (byte) 0), ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void P(int i) {
        g0(14, new t17(this, i, (byte) 1), ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void S() {
        n17 n17Var = this.j;
        n17Var.t();
        boolean m0 = n17Var.t.m0(9);
        e17 e17Var = this.p;
        if (m0) {
            g0(9, new r17(this, (byte) 10), ((u07) e17Var.b).c(), true);
        } else {
            g0(8, new r17(this, (byte) 11), ((u07) e17Var.b).c(), true);
        }
    }

    @Override // r07
    public final void V() {
        n17 n17Var = this.j;
        n17Var.t();
        boolean m0 = n17Var.t.m0(7);
        e17 e17Var = this.p;
        if (m0) {
            g0(7, new r17(this, (byte) 2), ((u07) e17Var.b).c(), true);
        } else {
            g0(6, new r17(this, (byte) 3), ((u07) e17Var.b).c(), true);
        }
    }

    @Override // r07
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new q17(this, j, (byte) 0), ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void b0() {
        g0(3, new r17(this, (byte) 8), ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void c(fw6 fw6Var) {
        if (fw6Var != null) {
            g0(20, new s17(this, fw6Var, -1), ((u07) this.p.b).c(), false);
        }
    }

    @Override // r07
    public final void d(fw6 fw6Var, int i) {
        if (fw6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new s17(this, fw6Var, i), ((u07) this.p.b).c(), false);
            }
        }
    }

    @Override // r07
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final zca zcaVar = new zca(str, Bundle.EMPTY);
            h0(zcaVar, 0, new f27(zcaVar, bundle, resultReceiver) { // from class: u17
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // f27
                public final void a(l07 l07Var) {
                    n17 n17Var = g27.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    lr5 m = n17Var.m(l07Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new a27(m, resultReceiver2, (byte) 0), mq3.a);
                    }
                }
            }, ((u07) this.p.b).c());
            return;
        }
        cea ceaVar = this.j.j;
        ceaVar.getClass();
        Bundle bundle2 = new Bundle();
        dea deaVar = ceaVar.a;
        bundle2.putInt(cea.b, 0);
        String str2 = cea.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(dea.f, deaVar.a);
        bundle3.putInt(dea.g, 0);
        bundle3.putInt(dea.h, 1011001300);
        bundle3.putString(dea.i, deaVar.b);
        bundle3.putString(dea.j, "");
        bundle3.putBinder(dea.l, deaVar.c);
        bundle3.putParcelable(dea.k, null);
        bundle3.putBundle(dea.m, deaVar.d);
        bundle3.putInt(dea.n, 10);
        MediaSession.Token token = deaVar.e;
        if (token != null) {
            bundle3.putParcelable(dea.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bl8 f0(yl8 yl8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        n74 U = yl8Var.U();
        boolean z = yl8Var.m0(16) && !yl8Var.P0();
        boolean z2 = U != null || pjf.i0(yl8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = b66.a;
            if (yl8Var.U() != null) {
                i = 7;
            } else {
                int h = yl8Var.h();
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
                        qf6.j(loa.k(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        jl8 a = z3i.a(this.A, yl8Var.q());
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
        bl8 bl8Var = obj;
        if (!this.y.isEmpty() && kn2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && kn2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (yl8Var.m0(17)) {
            int l0 = yl8Var.l0();
            int i8 = b66.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = yl8Var.j().a;
        float f2 = (yl8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        ww6 S0 = yl8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = yl8Var.k();
            j6 = yl8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            kn2 kn2Var = (kn2) this.x.get(i9);
            zca zcaVar = kn2Var.a;
            Bundle bundle2 = kn2Var.d;
            if (zcaVar != null) {
                Bundle bundle3 = zcaVar.c;
                String str3 = zcaVar.b;
                if (kn2Var.f && zcaVar.a == 0) {
                    ada adaVar = this.z;
                    if ((zcaVar != null && adaVar.a.contains(zcaVar)) || (((i5 = kn2Var.b) != -1 && a.a(i5)) || kn2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            qf6.j("You must specify an action to build a CustomAction");
                            return bl8Var;
                        }
                        qf6.j("You must specify a name to build a CustomAction");
                        return bl8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = b66.a;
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
            str = bl8Var;
            i3 = 0;
        }
        return new bl8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // r07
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
        zca zcaVar = new zca(str, bundle);
        boolean i = kn2.i(str);
        e17 e17Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(zcaVar, 0, new r17(this, zcaVar, bundle), ((u07) e17Var.b).c());
            return;
        }
        try {
            kn2 c = kn2.c(zcaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                log.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            zca zcaVar2 = c.a;
            if (zcaVar2 != null) {
                a7i.q(zcaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new r17(this, (s79) obj), ((u07) e17Var.b).c());
                return;
            }
            n17 n17Var = this.j;
            n17Var.t();
            yl8 yl8Var = n17Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!yl8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new r17(this, (byte) 6), ((u07) e17Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new w17(this, c, objArr == true ? 1 : 0), ((u07) e17Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((ww6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            log.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(zcaVar.b), e);
        }
    }

    public final void g0(int i, f27 f27Var, h27 h27Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (h27Var != null) {
            m0(new wl3(this, h27Var, i, f27Var, z));
            return;
        }
        log.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // r07
    public final void h() {
        g0(12, new r17(this, (byte) 5), ((u07) this.p.b).c(), true);
    }

    public final void h0(final zca zcaVar, final int i, final f27 f27Var, final h27 h27Var) {
        if (h27Var != null) {
            m0(new Runnable() { // from class: v17
                @Override // java.lang.Runnable
                public final void run() {
                    final g27 g27Var = g27.this;
                    final zca zcaVar2 = zcaVar;
                    final char c = i;
                    final f27 f27Var2 = f27Var;
                    g27Var.j0(h27Var, new f27() { // from class: y17
                        @Override // f27
                        public final void a(l07 l07Var) {
                            f27 f27Var3 = f27Var2;
                            oh2 oh2Var = g27.this.g;
                            zca zcaVar3 = zcaVar2;
                            if (zcaVar3 != null) {
                                if (!oh2Var.E(l07Var, zcaVar3)) {
                                    return;
                                }
                            } else if (!oh2Var.D(l07Var, c)) {
                                return;
                            }
                            try {
                                f27Var3.a(l07Var);
                            } catch (RemoteException e) {
                                log.h("MediaSessionLegacyStub", "Exception in " + l07Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = zcaVar;
        if (zcaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        log.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // r07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        h27 c = ((u07) this.p.b).c();
        c.getClass();
        l07 l07Var = new l07(c, 0, 0, false, null, Bundle.EMPTY);
        n17 n17Var = this.j;
        g27 g27Var = n17Var.h;
        Context context = n17Var.f;
        k17 k17Var = n17Var.d;
        KeyEvent a = xsh.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            n17Var.t();
            n17Var.e.getClass();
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
            dk6 dk6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                dk6 dk6Var2 = k17Var.a;
                if (dk6Var2 != null) {
                    k17Var.removeCallbacks(dk6Var2);
                    dk6 dk6Var3 = k17Var.a;
                    k17Var.a = null;
                    dk6Var = dk6Var3;
                }
                if (dk6Var != null) {
                    pjf.c0(k17Var, dk6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                dk6 dk6Var4 = k17Var.a;
                if (dk6Var4 != null) {
                    k17Var.removeCallbacks(dk6Var4);
                    dk6 dk6Var5 = k17Var.a;
                    k17Var.a = null;
                    dk6Var = dk6Var5;
                }
                if (dk6Var != null) {
                    pjf.c0(k17Var, dk6Var);
                }
            } else {
                dk6 dk6Var6 = k17Var.a;
                if (dk6Var6 == null) {
                    dk6 dk6Var7 = new dk6(k17Var, l07Var, a, (byte) 17);
                    k17Var.a = dk6Var7;
                    k17Var.postDelayed(dk6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (dk6Var6 != null) {
                    k17Var.removeCallbacks(dk6Var6);
                    k17Var.a = null;
                }
                z = true;
                if (!n17Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || n17Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    g27Var.S();
                    return true;
                }
            }
            z = false;
            if (!n17Var.x) {
            }
        }
        return false;
    }

    public final void j0(h27 h27Var, f27 f27Var) {
        if (this.j.i()) {
            return;
        }
        if (!((u07) this.p.b).a.isActive()) {
            log.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + h27Var.a.b);
            return;
        }
        l07 u = this.g.u(h27Var);
        if (u != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, u);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, u), j);
            try {
                f27Var.a(u);
                return;
            } catch (RemoteException e) {
                log.h("MediaSessionLegacyStub", "Exception in " + u, e);
                return;
            }
        }
        if (this.h.containsKey(h27Var)) {
            List list = (List) this.i.get(h27Var);
            list.getClass();
            list.add(f27Var);
            return;
        }
        e27 e27Var = new e27(h27Var);
        l07 l07Var = new l07(h27Var, 0, 0, this.k.j0(h27Var), e27Var, Bundle.EMPTY);
        ib6 l = this.j.l(l07Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(f27Var);
        this.i.put(h27Var, arrayList);
        l.b(new kv4((Object) l, (Object) new c27(this, h27Var, e27Var, l07Var), (byte) 0), new xe2(this, (byte) 3));
    }

    @Override // r07
    public final void k() {
        g0(1, new r17(this, (byte) 12), ((u07) this.p.b).c(), true);
    }

    public final void k0(final ww6 ww6Var, final boolean z, final boolean z2) {
        g0(31, new f27() { // from class: p17
            @Override // f27
            public final void a(l07 l07Var) {
                g27 g27Var = g27.this;
                wea o = g27Var.j.o(l07Var, vr5.u(ww6Var), -1, -9223372036854775807L);
                k44 k44Var = new k44(g27Var, l07Var, z, z2);
                o.b(new kv4(o, k44Var, (byte) 0), new xe2(g27Var, (byte) 3));
            }
        }, ((u07) this.p.b).c(), false);
    }

    public final boolean l0() {
        n17 n17Var = this.j;
        n17Var.t();
        return this.A.a(17) && n17Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        pjf.c0(this.j.l, runnable);
    }

    @Override // r07
    public final void n() {
        g0(1, new r17(this, (byte) 6), ((u07) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        n17 n17Var = this.j;
        e17 e17Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((u07) e17Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", n17Var.b);
                intent.setComponent(componentName);
                ((u07) e17Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(n17Var.f, 0, intent, B));
            }
        }
        il ilVar = this.q;
        if (ilVar != null) {
            n17Var.f.unregisterReceiver(ilVar);
        }
        jl jlVar = this.o;
        if (jlVar != null && !jlVar.f.getAndSet(true)) {
            jlVar.c.execute(new hl(jlVar, (byte) 0));
        }
        u07 u07Var = (u07) e17Var.b;
        MediaSession mediaSession = u07Var.a;
        u07Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                log.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        u07Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        jl jlVar;
        int i;
        vr5 vr5Var = this.y;
        ada adaVar = this.z;
        jl8 jl8Var = this.A;
        String str = kn2.h;
        tr5 tr5Var = new tr5(4);
        for (int i2 = 0; i2 < vr5Var.size(); i2++) {
            kn2 kn2Var = (kn2) vr5Var.get(i2);
            zca zcaVar = kn2Var.a;
            if ((zcaVar == null || !adaVar.a.contains(zcaVar)) && ((i = kn2Var.b) == -1 || !jl8Var.a(i))) {
                if (kn2Var.f) {
                    kn2Var = new kn2(kn2Var.a, kn2Var.b, kn2Var.c, new Bundle(kn2Var.d), false, kn2Var.e, kn2Var.g);
                }
                tr5Var.c(kn2Var);
            } else {
                tr5Var.c(kn2Var);
            }
        }
        this.x = kn2.f(tr5Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((jlVar = this.o) != null && jlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !kn2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !kn2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || kn2.b(2, this.x)) ? false : true);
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
        ((u07) this.p.b).a.setExtras(bundle);
    }

    @Override // r07
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(yl8 yl8Var) {
        m0(new z17(this, yl8Var, (byte) 1));
    }

    @Override // r07
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // r07
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // r07
    public final void w() {
        g0(2, new r17(this, (byte) 7), ((u07) this.p.b).c(), true);
    }

    @Override // r07
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
