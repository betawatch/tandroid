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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class n07 extends az6 {
    public static final int B;
    public ki8 A;
    public final oz6 g;
    public final qt h;
    public final qt i;
    public final vz6 j;
    public final tp9 k;
    public final a80 l;
    public final d1 m;
    public final boolean n;
    public final bl o;
    public final nz6 p;
    public final al q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public a80 u;
    public byte v;
    public final Bundle w;
    public kq5 x;
    public kq5 y;
    public bca z;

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
    public n07(vz6 vz6Var, Uri uri, Handler handler, Bundle bundle, bc9 bc9Var, bc9 bc9Var2, bca bcaVar, ki8 ki8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        nz6 nz6Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = vz6Var;
        boolean z2 = true;
        this.s = true;
        this.x = bc9Var;
        this.y = bc9Var2;
        this.z = bcaVar;
        this.A = ki8Var;
        this.w = new Bundle(bundle2);
        this.h = new qt(0);
        this.i = new qt(0);
        Context context = vz6Var.f;
        this.k = tp9.G0(context);
        this.l = new a80(this);
        oz6 oz6Var = new oz6(vz6Var);
        this.g = oz6Var;
        this.t = 300000;
        this.m = new d1(vz6Var.l.getLooper(), oz6Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = ifc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!bc9Var2.isEmpty()) {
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
                            rid.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        al alVar = new al(this, (byte) 9);
                        this.q = alVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = ifc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(alVar, intentFilter);
                        } else {
                            context.registerReceiver(alVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", vz6Var.i});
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
                    nz6Var = new nz6(context, str, componentName2, pendingIntent, bundle3);
                    this.p = nz6Var;
                    if (i >= 31 && componentName != null) {
                        y00.z(nz6Var, componentName);
                    }
                    nz6Var.I(this, handler);
                    this.o = z ? new bl(context, new wz6(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!bc9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", vz6Var.i});
        if (i >= 31) {
        }
        nz6Var = new nz6(context, str, componentName2, pendingIntent, bundle3);
        this.p = nz6Var;
        if (i >= 31) {
            y00.z(nz6Var, componentName);
        }
        nz6Var.I(this, handler);
        this.o = z ? new bl(context, new wz6(this, (byte) 0)) : null;
    }

    public static dv6 e0(String str, Uri uri, String str2, Bundle bundle) {
        qu6 qu6Var = new qu6();
        if (str == null) {
            str = "";
        }
        qu6Var.a = str;
        wn3 wn3Var = new wn3((byte) 17, false);
        wn3Var.b = uri;
        wn3Var.c = str2;
        wn3Var.d = bundle;
        qu6Var.i = new zu6(wn3Var);
        return qu6Var.a();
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

    @Override // az6
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // az6
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // az6
    public final void E(lu6 lu6Var) {
        if (lu6Var == null) {
            return;
        }
        g0(20, new e07(this, lu6Var, (byte) 1), ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void F() {
        g0(11, new zz6(this, (byte) 4), ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void G(long j) {
        g0(5, new yz6(this, j, (byte) 1), ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new m07() { // from class: i07
            @Override // m07
            public final void a(uy6 uy6Var) {
                vz6 vz6Var = n07.this.j;
                vz6Var.t();
                vz6Var.t.d(f);
            }
        }, ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void K(j59 j59Var) {
        L(j59Var);
    }

    @Override // az6
    public final void L(j59 j59Var) {
        h59 c = k46.c(j59Var);
        if (c != null) {
            h0(null, 40010, new zz6(this, c), ((dz6) this.p.b).c());
            return;
        }
        rid.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + j59Var);
    }

    @Override // az6
    public final void M(int i) {
        g0(15, new b07(this, i, (byte) 0), ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void P(int i) {
        g0(14, new b07(this, i, (byte) 1), ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void S() {
        vz6 vz6Var = this.j;
        vz6Var.t();
        boolean m0 = vz6Var.t.m0(9);
        nz6 nz6Var = this.p;
        if (m0) {
            g0(9, new zz6(this, (byte) 10), ((dz6) nz6Var.b).c(), true);
        } else {
            g0(8, new zz6(this, (byte) 11), ((dz6) nz6Var.b).c(), true);
        }
    }

    @Override // az6
    public final void V() {
        vz6 vz6Var = this.j;
        vz6Var.t();
        boolean m0 = vz6Var.t.m0(7);
        nz6 nz6Var = this.p;
        if (m0) {
            g0(7, new zz6(this, (byte) 2), ((dz6) nz6Var.b).c(), true);
        } else {
            g0(6, new zz6(this, (byte) 3), ((dz6) nz6Var.b).c(), true);
        }
    }

    @Override // az6
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new yz6(this, j, (byte) 0), ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void b0() {
        g0(3, new zz6(this, (byte) 8), ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void c(lu6 lu6Var) {
        if (lu6Var != null) {
            g0(20, new a07(this, lu6Var, -1), ((dz6) this.p.b).c(), false);
        }
    }

    @Override // az6
    public final void d(lu6 lu6Var, int i) {
        if (lu6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new a07(this, lu6Var, i), ((dz6) this.p.b).c(), false);
            }
        }
    }

    @Override // az6
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final aca acaVar = new aca(str, Bundle.EMPTY);
            h0(acaVar, 0, new m07(acaVar, bundle, resultReceiver) { // from class: c07
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // m07
                public final void a(uy6 uy6Var) {
                    vz6 vz6Var = n07.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    yp5 m = vz6Var.m(uy6Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new mp6(m, resultReceiver2, (byte) 14), tp3.a);
                    }
                }
            }, ((dz6) this.p.b).c());
            return;
        }
        dda ddaVar = this.j.j;
        ddaVar.getClass();
        Bundle bundle2 = new Bundle();
        eda edaVar = ddaVar.a;
        bundle2.putInt(dda.b, 0);
        String str2 = dda.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(eda.f, edaVar.a);
        bundle3.putInt(eda.g, 0);
        bundle3.putInt(eda.h, 1011001300);
        bundle3.putString(eda.i, edaVar.b);
        bundle3.putString(eda.j, "");
        bundle3.putBinder(eda.l, edaVar.c);
        bundle3.putParcelable(eda.k, null);
        bundle3.putBundle(eda.m, edaVar.d);
        bundle3.putInt(eda.n, 10);
        MediaSession.Token token = edaVar.e;
        if (token != null) {
            bundle3.putParcelable(eda.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final di8 f0(zi8 zi8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        i74 U = zi8Var.U();
        boolean z = zi8Var.m0(16) && !zi8Var.P0();
        boolean z2 = U != null || ifc.d0(zi8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = k46.a;
            if (zi8Var.U() != null) {
                i = 7;
            } else {
                int h = zi8Var.h();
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
                        no5.i(mk9.k(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        ki8 a = axe.a(this.A, zi8Var.q());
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
        di8 di8Var = obj;
        if (!this.y.isEmpty() && io2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && io2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (zi8Var.m0(17)) {
            int l0 = zi8Var.l0();
            int i8 = k46.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = zi8Var.f().a;
        float f2 = (zi8Var.i() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        dv6 S0 = zi8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = zi8Var.k();
            j6 = zi8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            io2 io2Var = (io2) this.x.get(i9);
            aca acaVar = io2Var.a;
            Bundle bundle2 = io2Var.d;
            if (acaVar != null) {
                Bundle bundle3 = acaVar.c;
                String str3 = acaVar.b;
                if (io2Var.f && acaVar.a == 0) {
                    bca bcaVar = this.z;
                    if ((acaVar != null && bcaVar.a.contains(acaVar)) || (((i5 = io2Var.b) != -1 && a.a(i5)) || io2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            no5.i("You must specify an action to build a CustomAction");
                            return di8Var;
                        }
                        no5.i("You must specify a name to build a CustomAction");
                        return di8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = k46.a;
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
            str = di8Var;
            i3 = 0;
        }
        return new di8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // az6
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
        aca acaVar = new aca(str, bundle);
        boolean i = io2.i(str);
        nz6 nz6Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(acaVar, 0, new zz6(this, acaVar, bundle), ((dz6) nz6Var.b).c());
            return;
        }
        try {
            io2 c = io2.c(acaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                rid.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            aca acaVar2 = c.a;
            if (acaVar2 != null) {
                kze.p(acaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new zz6(this, (h59) obj), ((dz6) nz6Var.b).c());
                return;
            }
            vz6 vz6Var = this.j;
            vz6Var.t();
            zi8 zi8Var = vz6Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!zi8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new zz6(this, (byte) 6), ((dz6) nz6Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new e07(this, c, objArr == true ? 1 : 0), ((dz6) nz6Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((dv6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            rid.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(acaVar.b), e);
        }
    }

    public final void g0(int i, m07 m07Var, o07 o07Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (o07Var != null) {
            m0(new nl3(this, o07Var, i, m07Var, z));
            return;
        }
        rid.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // az6
    public final void h() {
        g0(12, new zz6(this, (byte) 5), ((dz6) this.p.b).c(), true);
    }

    public final void h0(final aca acaVar, final int i, final m07 m07Var, final o07 o07Var) {
        if (o07Var != null) {
            m0(new Runnable() { // from class: d07
                @Override // java.lang.Runnable
                public final void run() {
                    final n07 n07Var = n07.this;
                    final aca acaVar2 = acaVar;
                    final char c = i;
                    final m07 m07Var2 = m07Var;
                    n07Var.j0(o07Var, new m07() { // from class: g07
                        @Override // m07
                        public final void a(uy6 uy6Var) {
                            m07 m07Var3 = m07Var2;
                            oz6 oz6Var = n07.this.g;
                            aca acaVar3 = acaVar2;
                            if (acaVar3 != null) {
                                if (!oz6Var.a0(uy6Var, acaVar3)) {
                                    return;
                                }
                            } else if (!oz6Var.Z(uy6Var, c)) {
                                return;
                            }
                            try {
                                m07Var3.a(uy6Var);
                            } catch (RemoteException e) {
                                rid.g("MediaSessionLegacyStub", "Exception in " + uy6Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = acaVar;
        if (acaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        rid.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // az6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        o07 c = ((dz6) this.p.b).c();
        c.getClass();
        uy6 uy6Var = new uy6(c, 0, 0, false, null, Bundle.EMPTY);
        vz6 vz6Var = this.j;
        n07 n07Var = vz6Var.h;
        Context context = vz6Var.f;
        sz6 sz6Var = vz6Var.d;
        KeyEvent a = ile.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            vz6Var.t();
            vz6Var.e.getClass();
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
            aj6 aj6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                aj6 aj6Var2 = sz6Var.a;
                if (aj6Var2 != null) {
                    sz6Var.removeCallbacks(aj6Var2);
                    aj6 aj6Var3 = sz6Var.a;
                    sz6Var.a = null;
                    aj6Var = aj6Var3;
                }
                if (aj6Var != null) {
                    ifc.X(sz6Var, aj6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                aj6 aj6Var4 = sz6Var.a;
                if (aj6Var4 != null) {
                    sz6Var.removeCallbacks(aj6Var4);
                    aj6 aj6Var5 = sz6Var.a;
                    sz6Var.a = null;
                    aj6Var = aj6Var5;
                }
                if (aj6Var != null) {
                    ifc.X(sz6Var, aj6Var);
                }
            } else {
                aj6 aj6Var6 = sz6Var.a;
                if (aj6Var6 == null) {
                    aj6 aj6Var7 = new aj6(sz6Var, uy6Var, a, (byte) 11);
                    sz6Var.a = aj6Var7;
                    sz6Var.postDelayed(aj6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (aj6Var6 != null) {
                    sz6Var.removeCallbacks(aj6Var6);
                    sz6Var.a = null;
                }
                z = true;
                if (!vz6Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || vz6Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    n07Var.S();
                    return true;
                }
            }
            z = false;
            if (!vz6Var.x) {
            }
        }
        return false;
    }

    public final void j0(o07 o07Var, m07 m07Var) {
        if (this.j.i()) {
            return;
        }
        if (!((dz6) this.p.b).a.isActive()) {
            rid.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + o07Var.a.b);
            return;
        }
        uy6 M = this.g.M(o07Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                m07Var.a(M);
                return;
            } catch (RemoteException e) {
                rid.g("MediaSessionLegacyStub", "Exception in " + M, e);
                return;
            }
        }
        if (this.h.containsKey(o07Var)) {
            List list = (List) this.i.get(o07Var);
            list.getClass();
            list.add(m07Var);
            return;
        }
        k07 k07Var = new k07(o07Var);
        uy6 uy6Var = new uy6(o07Var, 0, 0, this.k.H0(o07Var), k07Var, Bundle.EMPTY);
        v96 l = this.j.l(uy6Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(m07Var);
        this.i.put(o07Var, arrayList);
        l.b(new zt4((Object) l, (Object) new wn3(this, o07Var, k07Var, uy6Var), (byte) 0), new vf2(this, (byte) 4));
    }

    @Override // az6
    public final void k() {
        g0(1, new zz6(this, (byte) 12), ((dz6) this.p.b).c(), true);
    }

    public final void k0(final dv6 dv6Var, final boolean z, final boolean z2) {
        g0(31, new m07() { // from class: xz6
            @Override // m07
            public final void a(uy6 uy6Var) {
                n07 n07Var = n07.this;
                zda o = n07Var.j.o(uy6Var, kq5.u(dv6Var), -1, -9223372036854775807L);
                h44 h44Var = new h44();
                h44Var.d = n07Var;
                h44Var.c = uy6Var;
                h44Var.a = z;
                h44Var.b = z2;
                o.b(new zt4(o, h44Var, (byte) 0), new vf2(n07Var, (byte) 4));
            }
        }, ((dz6) this.p.b).c(), false);
    }

    public final boolean l0() {
        vz6 vz6Var = this.j;
        vz6Var.t();
        return this.A.a(17) && vz6Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        ifc.X(this.j.l, runnable);
    }

    @Override // az6
    public final void n() {
        g0(1, new zz6(this, (byte) 6), ((dz6) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        vz6 vz6Var = this.j;
        nz6 nz6Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((dz6) nz6Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", vz6Var.b);
                intent.setComponent(componentName);
                ((dz6) nz6Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(vz6Var.f, 0, intent, B));
            }
        }
        al alVar = this.q;
        if (alVar != null) {
            vz6Var.f.unregisterReceiver(alVar);
        }
        bl blVar = this.o;
        if (blVar != null && !blVar.f.getAndSet(true)) {
            blVar.c.execute(new zk(blVar, (byte) 0));
        }
        dz6 dz6Var = (dz6) nz6Var.b;
        MediaSession mediaSession = dz6Var.a;
        dz6Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                rid.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        dz6Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        bl blVar;
        int i;
        kq5 kq5Var = this.y;
        bca bcaVar = this.z;
        ki8 ki8Var = this.A;
        String str = io2.h;
        hq5 hq5Var = new hq5(4);
        for (int i2 = 0; i2 < kq5Var.size(); i2++) {
            io2 io2Var = (io2) kq5Var.get(i2);
            aca acaVar = io2Var.a;
            if ((acaVar == null || !bcaVar.a.contains(acaVar)) && ((i = io2Var.b) == -1 || !ki8Var.a(i))) {
                if (io2Var.f) {
                    io2Var = new io2(io2Var.a, io2Var.b, io2Var.c, new Bundle(io2Var.d), false, io2Var.e, io2Var.g);
                }
                hq5Var.c(io2Var);
            } else {
                hq5Var.c(io2Var);
            }
        }
        this.x = io2.f(hq5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((blVar = this.o) != null && blVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !io2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !io2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || io2.b(2, this.x)) ? false : true);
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
        ((dz6) this.p.b).a.setExtras(bundle);
    }

    @Override // az6
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(zi8 zi8Var) {
        m0(new h07(this, zi8Var, (byte) 1));
    }

    @Override // az6
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // az6
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // az6
    public final void w() {
        g0(2, new zz6(this, (byte) 7), ((dz6) this.p.b).c(), true);
    }

    @Override // az6
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
