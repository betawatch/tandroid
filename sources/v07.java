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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class v07 extends iz6 {
    public static final int B;
    public jj8 A;
    public final wz6 g;
    public final ps h;
    public final ps i;
    public final d07 j;
    public final rq9 k;
    public final a70 l;
    public final d1 m;
    public final boolean n;
    public final bk o;
    public final vz6 p;
    public final ak q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public a70 u;
    public byte v;
    public final Bundle w;
    public sq5 x;
    public sq5 y;
    public bda z;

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
    public v07(d07 d07Var, Uri uri, Handler handler, Bundle bundle, yc9 yc9Var, yc9 yc9Var2, bda bdaVar, jj8 jj8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        vz6 vz6Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = d07Var;
        boolean z2 = true;
        this.s = true;
        this.x = yc9Var;
        this.y = yc9Var2;
        this.z = bdaVar;
        this.A = jj8Var;
        this.w = new Bundle(bundle2);
        this.h = new ps(0);
        this.i = new ps(0);
        Context context = d07Var.f;
        this.k = rq9.G0(context);
        this.l = new a70(this);
        wz6 wz6Var = new wz6(d07Var);
        this.g = wz6Var;
        this.t = 300000;
        this.m = new d1(d07Var.l.getLooper(), wz6Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = egc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!yc9Var2.isEmpty()) {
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
                            xjd.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        ak akVar = new ak(this, (byte) 9);
                        this.q = akVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = egc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(akVar, intentFilter);
                        } else {
                            context.registerReceiver(akVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", d07Var.i});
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
                    vz6Var = new vz6(context, str, componentName2, pendingIntent, bundle3);
                    this.p = vz6Var;
                    if (i >= 31 && componentName != null) {
                        yz.z(vz6Var, componentName);
                    }
                    vz6Var.K(this, handler);
                    this.o = z ? new bk(context, new e07(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!yc9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", d07Var.i});
        if (i >= 31) {
        }
        vz6Var = new vz6(context, str, componentName2, pendingIntent, bundle3);
        this.p = vz6Var;
        if (i >= 31) {
            yz.z(vz6Var, componentName);
        }
        vz6Var.K(this, handler);
        this.o = z ? new bk(context, new e07(this, (byte) 0)) : null;
    }

    public static lv6 e0(String str, Uri uri, String str2, Bundle bundle) {
        yu6 yu6Var = new yu6();
        if (str == null) {
            str = "";
        }
        yu6Var.a = str;
        cn3 cn3Var = new cn3((byte) 17, false);
        cn3Var.b = uri;
        cn3Var.c = str2;
        cn3Var.d = bundle;
        yu6Var.i = new hv6(cn3Var);
        return yu6Var.a();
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

    @Override // iz6
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // iz6
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // iz6
    public final void E(tu6 tu6Var) {
        if (tu6Var == null) {
            return;
        }
        g0(20, new m07(this, tu6Var, (byte) 1), ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void F() {
        g0(11, new h07(this, (byte) 4), ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void G(long j) {
        g0(5, new g07(this, j, (byte) 1), ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new u07() { // from class: q07
            @Override // u07
            public final void a(cz6 cz6Var) {
                d07 d07Var = v07.this.j;
                d07Var.t();
                d07Var.t.d(f);
            }
        }, ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void K(i69 i69Var) {
        L(i69Var);
    }

    @Override // iz6
    public final void L(i69 i69Var) {
        g69 c = s46.c(i69Var);
        if (c != null) {
            h0(null, 40010, new h07(this, c), ((lz6) this.p.b).c());
            return;
        }
        xjd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + i69Var);
    }

    @Override // iz6
    public final void M(int i) {
        g0(15, new j07(this, i, (byte) 0), ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void P(int i) {
        g0(14, new j07(this, i, (byte) 1), ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void S() {
        d07 d07Var = this.j;
        d07Var.t();
        boolean m0 = d07Var.t.m0(9);
        vz6 vz6Var = this.p;
        if (m0) {
            g0(9, new h07(this, (byte) 10), ((lz6) vz6Var.b).c(), true);
        } else {
            g0(8, new h07(this, (byte) 11), ((lz6) vz6Var.b).c(), true);
        }
    }

    @Override // iz6
    public final void V() {
        d07 d07Var = this.j;
        d07Var.t();
        boolean m0 = d07Var.t.m0(7);
        vz6 vz6Var = this.p;
        if (m0) {
            g0(7, new h07(this, (byte) 2), ((lz6) vz6Var.b).c(), true);
        } else {
            g0(6, new h07(this, (byte) 3), ((lz6) vz6Var.b).c(), true);
        }
    }

    @Override // iz6
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new g07(this, j, (byte) 0), ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void b0() {
        g0(3, new h07(this, (byte) 8), ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void c(tu6 tu6Var) {
        if (tu6Var != null) {
            g0(20, new i07(this, tu6Var, -1), ((lz6) this.p.b).c(), false);
        }
    }

    @Override // iz6
    public final void d(tu6 tu6Var, int i) {
        if (tu6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new i07(this, tu6Var, i), ((lz6) this.p.b).c(), false);
            }
        }
    }

    @Override // iz6
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final ada adaVar = new ada(str, Bundle.EMPTY);
            h0(adaVar, 0, new u07(adaVar, bundle, resultReceiver) { // from class: k07
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // u07
                public final void a(cz6 cz6Var) {
                    d07 d07Var = v07.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    gq5 m = d07Var.m(cz6Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new vp6(m, resultReceiver2, (byte) 14), zo3.a);
                    }
                }
            }, ((lz6) this.p.b).c());
            return;
        }
        dea deaVar = this.j.j;
        deaVar.getClass();
        Bundle bundle2 = new Bundle();
        eea eeaVar = deaVar.a;
        bundle2.putInt(dea.b, 0);
        String str2 = dea.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(eea.f, eeaVar.a);
        bundle3.putInt(eea.g, 0);
        bundle3.putInt(eea.h, 1011001300);
        bundle3.putString(eea.i, eeaVar.b);
        bundle3.putString(eea.j, "");
        bundle3.putBinder(eea.l, eeaVar.c);
        bundle3.putParcelable(eea.k, null);
        bundle3.putBundle(eea.m, eeaVar.d);
        bundle3.putInt(eea.n, 10);
        MediaSession.Token token = eeaVar.e;
        if (token != null) {
            bundle3.putParcelable(eea.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cj8 f0(yj8 yj8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        p64 U = yj8Var.U();
        boolean z = yj8Var.m0(16) && !yj8Var.P0();
        boolean z2 = U != null || egc.d0(yj8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = s46.a;
            if (yj8Var.U() != null) {
                i = 7;
            } else {
                int h = yj8Var.h();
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
                        wd6.i(jl9.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        jj8 a = iye.a(this.A, yj8Var.q());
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
        cj8 cj8Var = obj;
        if (!this.y.isEmpty() && ln2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && ln2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (yj8Var.m0(17)) {
            int l0 = yj8Var.l0();
            int i8 = s46.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = yj8Var.f().a;
        float f2 = (yj8Var.i() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        lv6 S0 = yj8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = yj8Var.k();
            j6 = yj8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            ln2 ln2Var = (ln2) this.x.get(i9);
            ada adaVar = ln2Var.a;
            Bundle bundle2 = ln2Var.d;
            if (adaVar != null) {
                Bundle bundle3 = adaVar.c;
                String str3 = adaVar.b;
                if (ln2Var.f && adaVar.a == 0) {
                    bda bdaVar = this.z;
                    if ((adaVar != null && bdaVar.a.contains(adaVar)) || (((i5 = ln2Var.b) != -1 && a.a(i5)) || ln2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            wd6.i("You must specify an action to build a CustomAction");
                            return cj8Var;
                        }
                        wd6.i("You must specify a name to build a CustomAction");
                        return cj8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = s46.a;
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
            str = cj8Var;
            i3 = 0;
        }
        return new cj8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // iz6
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
        ada adaVar = new ada(str, bundle);
        boolean i = ln2.i(str);
        vz6 vz6Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(adaVar, 0, new h07(this, adaVar, bundle), ((lz6) vz6Var.b).c());
            return;
        }
        try {
            ln2 c = ln2.c(adaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                xjd.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            ada adaVar2 = c.a;
            if (adaVar2 != null) {
                u0f.p(adaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new h07(this, (g69) obj), ((lz6) vz6Var.b).c());
                return;
            }
            d07 d07Var = this.j;
            d07Var.t();
            yj8 yj8Var = d07Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!yj8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new h07(this, (byte) 6), ((lz6) vz6Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new m07(this, c, objArr == true ? 1 : 0), ((lz6) vz6Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((lv6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            xjd.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(adaVar.b), e);
        }
    }

    public final void g0(int i, u07 u07Var, w07 w07Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (w07Var != null) {
            m0(new sk3(this, w07Var, i, u07Var, z));
            return;
        }
        xjd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // iz6
    public final void h() {
        g0(12, new h07(this, (byte) 5), ((lz6) this.p.b).c(), true);
    }

    public final void h0(final ada adaVar, final int i, final u07 u07Var, final w07 w07Var) {
        if (w07Var != null) {
            m0(new Runnable() { // from class: l07
                @Override // java.lang.Runnable
                public final void run() {
                    final v07 v07Var = v07.this;
                    final ada adaVar2 = adaVar;
                    final char c = i;
                    final u07 u07Var2 = u07Var;
                    v07Var.j0(w07Var, new u07() { // from class: o07
                        @Override // u07
                        public final void a(cz6 cz6Var) {
                            u07 u07Var3 = u07Var2;
                            wz6 wz6Var = v07.this.g;
                            ada adaVar3 = adaVar2;
                            if (adaVar3 != null) {
                                if (!wz6Var.a0(cz6Var, adaVar3)) {
                                    return;
                                }
                            } else if (!wz6Var.Z(cz6Var, c)) {
                                return;
                            }
                            try {
                                u07Var3.a(cz6Var);
                            } catch (RemoteException e) {
                                xjd.g("MediaSessionLegacyStub", "Exception in " + cz6Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = adaVar;
        if (adaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        xjd.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // iz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        w07 c = ((lz6) this.p.b).c();
        c.getClass();
        cz6 cz6Var = new cz6(c, 0, 0, false, null, Bundle.EMPTY);
        d07 d07Var = this.j;
        v07 v07Var = d07Var.h;
        Context context = d07Var.f;
        a07 a07Var = d07Var.d;
        KeyEvent a = pme.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            d07Var.t();
            d07Var.e.getClass();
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
            ij6 ij6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                ij6 ij6Var2 = a07Var.a;
                if (ij6Var2 != null) {
                    a07Var.removeCallbacks(ij6Var2);
                    ij6 ij6Var3 = a07Var.a;
                    a07Var.a = null;
                    ij6Var = ij6Var3;
                }
                if (ij6Var != null) {
                    egc.X(a07Var, ij6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                ij6 ij6Var4 = a07Var.a;
                if (ij6Var4 != null) {
                    a07Var.removeCallbacks(ij6Var4);
                    ij6 ij6Var5 = a07Var.a;
                    a07Var.a = null;
                    ij6Var = ij6Var5;
                }
                if (ij6Var != null) {
                    egc.X(a07Var, ij6Var);
                }
            } else {
                ij6 ij6Var6 = a07Var.a;
                if (ij6Var6 == null) {
                    ij6 ij6Var7 = new ij6(a07Var, cz6Var, a, (byte) 11);
                    a07Var.a = ij6Var7;
                    a07Var.postDelayed(ij6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (ij6Var6 != null) {
                    a07Var.removeCallbacks(ij6Var6);
                    a07Var.a = null;
                }
                z = true;
                if (!d07Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || d07Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    v07Var.S();
                    return true;
                }
            }
            z = false;
            if (!d07Var.x) {
            }
        }
        return false;
    }

    public final void j0(w07 w07Var, u07 u07Var) {
        if (this.j.i()) {
            return;
        }
        if (!((lz6) this.p.b).a.isActive()) {
            xjd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + w07Var.a.b);
            return;
        }
        cz6 M = this.g.M(w07Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                u07Var.a(M);
                return;
            } catch (RemoteException e) {
                xjd.g("MediaSessionLegacyStub", "Exception in " + M, e);
                return;
            }
        }
        if (this.h.containsKey(w07Var)) {
            List list = (List) this.i.get(w07Var);
            list.getClass();
            list.add(u07Var);
            return;
        }
        s07 s07Var = new s07(w07Var);
        cz6 cz6Var = new cz6(w07Var, 0, 0, this.k.H0(w07Var), s07Var, Bundle.EMPTY);
        da6 l = this.j.l(cz6Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(u07Var);
        this.i.put(w07Var, arrayList);
        l.b(new zt4((Object) l, (Object) new cn3(this, w07Var, s07Var, cz6Var), (byte) 0), new ze2(this, (byte) 4));
    }

    @Override // iz6
    public final void k() {
        g0(1, new h07(this, (byte) 12), ((lz6) this.p.b).c(), true);
    }

    public final void k0(final lv6 lv6Var, final boolean z, final boolean z2) {
        g0(31, new u07() { // from class: f07
            @Override // u07
            public final void a(cz6 cz6Var) {
                v07 v07Var = v07.this;
                zea o = v07Var.j.o(cz6Var, sq5.u(lv6Var), -1, -9223372036854775807L);
                o34 o34Var = new o34();
                o34Var.d = v07Var;
                o34Var.c = cz6Var;
                o34Var.a = z;
                o34Var.b = z2;
                o.b(new zt4(o, o34Var, (byte) 0), new ze2(v07Var, (byte) 4));
            }
        }, ((lz6) this.p.b).c(), false);
    }

    public final boolean l0() {
        d07 d07Var = this.j;
        d07Var.t();
        return this.A.a(17) && d07Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        egc.X(this.j.l, runnable);
    }

    @Override // iz6
    public final void n() {
        g0(1, new h07(this, (byte) 6), ((lz6) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        d07 d07Var = this.j;
        vz6 vz6Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((lz6) vz6Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", d07Var.b);
                intent.setComponent(componentName);
                ((lz6) vz6Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(d07Var.f, 0, intent, B));
            }
        }
        ak akVar = this.q;
        if (akVar != null) {
            d07Var.f.unregisterReceiver(akVar);
        }
        bk bkVar = this.o;
        if (bkVar != null && !bkVar.f.getAndSet(true)) {
            bkVar.c.execute(new zj(bkVar, (byte) 0));
        }
        lz6 lz6Var = (lz6) vz6Var.b;
        MediaSession mediaSession = lz6Var.a;
        lz6Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                xjd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        lz6Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        bk bkVar;
        int i;
        sq5 sq5Var = this.y;
        bda bdaVar = this.z;
        jj8 jj8Var = this.A;
        String str = ln2.h;
        pq5 pq5Var = new pq5(4);
        for (int i2 = 0; i2 < sq5Var.size(); i2++) {
            ln2 ln2Var = (ln2) sq5Var.get(i2);
            ada adaVar = ln2Var.a;
            if ((adaVar == null || !bdaVar.a.contains(adaVar)) && ((i = ln2Var.b) == -1 || !jj8Var.a(i))) {
                if (ln2Var.f) {
                    ln2Var = new ln2(ln2Var.a, ln2Var.b, ln2Var.c, new Bundle(ln2Var.d), false, ln2Var.e, ln2Var.g);
                }
                pq5Var.c(ln2Var);
            } else {
                pq5Var.c(ln2Var);
            }
        }
        this.x = ln2.f(pq5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((bkVar = this.o) != null && bkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !ln2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !ln2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || ln2.b(2, this.x)) ? false : true);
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
        ((lz6) this.p.b).a.setExtras(bundle);
    }

    @Override // iz6
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(yj8 yj8Var) {
        m0(new p07(this, yj8Var, (byte) 1));
    }

    @Override // iz6
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // iz6
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // iz6
    public final void w() {
        g0(2, new h07(this, (byte) 7), ((lz6) this.p.b).c(), true);
    }

    @Override // iz6
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
