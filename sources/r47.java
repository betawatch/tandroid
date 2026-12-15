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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class r47 extends e37 {
    public static final int B;
    public qo8 A;
    public final s37 g;
    public final pt h;
    public final pt i;
    public final a47 j;
    public final vv9 k;
    public final j80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final r37 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public j80 u;
    public byte v;
    public final Bundle w;
    public wu5 x;
    public wu5 y;
    public kia z;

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
    public r47(a47 a47Var, Uri uri, Handler handler, Bundle bundle, fi9 fi9Var, fi9 fi9Var2, kia kiaVar, qo8 qo8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        r37 r37Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = a47Var;
        boolean z2 = true;
        this.s = true;
        this.x = fi9Var;
        this.y = fi9Var2;
        this.z = kiaVar;
        this.A = qo8Var;
        this.w = new Bundle(bundle2);
        this.h = new pt(0);
        this.i = new pt(0);
        Context context = a47Var.f;
        this.k = vv9.C(context);
        this.l = new j80(this);
        s37 s37Var = new s37(a47Var);
        this.g = s37Var;
        this.t = 300000;
        this.m = new d1(a47Var.l.getLooper(), s37Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = gmc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!fi9Var2.isEmpty()) {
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
                            zpd.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        uk ukVar = new uk(this, (byte) 9);
                        this.q = ukVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = gmc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(ukVar, intentFilter);
                        } else {
                            context.registerReceiver(ukVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", a47Var.i});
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
                    r37Var = new r37(context, str, componentName2, pendingIntent, bundle3);
                    this.p = r37Var;
                    if (i >= 31 && componentName != null) {
                        fz.B(r37Var, componentName);
                    }
                    r37Var.P(this, handler);
                    this.o = z ? new vk(context, new b47(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!fi9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", a47Var.i});
        if (i >= 31) {
        }
        r37Var = new r37(context, str, componentName2, pendingIntent, bundle3);
        this.p = r37Var;
        if (i >= 31) {
            fz.B(r37Var, componentName);
        }
        r37Var.P(this, handler);
        this.o = z ? new vk(context, new b47(this, (byte) 0)) : null;
    }

    public static hz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        uy6 uy6Var = new uy6();
        if (str == null) {
            str = "";
        }
        uy6Var.a = str;
        jp3 jp3Var = new jp3((byte) 17, false);
        jp3Var.b = uri;
        jp3Var.c = str2;
        jp3Var.d = bundle;
        uy6Var.i = new dz6(jp3Var);
        return uy6Var.a();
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

    @Override // e37
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // e37
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // e37
    public final void E(py6 py6Var) {
        if (py6Var == null) {
            return;
        }
        g0(20, new j47(this, py6Var, (byte) 1), ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void F() {
        g0(11, new e47(this, (byte) 4), ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void G(long j) {
        g0(5, new d47(this, j, (byte) 1), ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new q47() { // from class: n47
            @Override // q47
            public final void a(x27 x27Var) {
                a47 a47Var = r47.this.j;
                a47Var.t();
                a47Var.t.c(f);
            }
        }, ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void K(tb9 tb9Var) {
        L(tb9Var);
    }

    @Override // e37
    public final void L(tb9 tb9Var) {
        rb9 c = a96.c(tb9Var);
        if (c != null) {
            h0(null, 40010, new e47(this, c), ((h37) this.p.b).c());
            return;
        }
        zpd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + tb9Var);
    }

    @Override // e37
    public final void M(int i) {
        g0(15, new g47(this, i, (byte) 0), ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void P(int i) {
        g0(14, new g47(this, i, (byte) 1), ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void S() {
        a47 a47Var = this.j;
        a47Var.t();
        boolean m0 = a47Var.t.m0(9);
        r37 r37Var = this.p;
        if (m0) {
            g0(9, new e47(this, (byte) 10), ((h37) r37Var.b).c(), true);
        } else {
            g0(8, new e47(this, (byte) 11), ((h37) r37Var.b).c(), true);
        }
    }

    @Override // e37
    public final void V() {
        a47 a47Var = this.j;
        a47Var.t();
        boolean m0 = a47Var.t.m0(7);
        r37 r37Var = this.p;
        if (m0) {
            g0(7, new e47(this, (byte) 2), ((h37) r37Var.b).c(), true);
        } else {
            g0(6, new e47(this, (byte) 3), ((h37) r37Var.b).c(), true);
        }
    }

    @Override // e37
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new d47(this, j, (byte) 0), ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void b0() {
        g0(3, new e47(this, (byte) 8), ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void c(py6 py6Var) {
        if (py6Var != null) {
            g0(20, new f47(this, py6Var, -1), ((h37) this.p.b).c(), false);
        }
    }

    @Override // e37
    public final void d(py6 py6Var, int i) {
        if (py6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new f47(this, py6Var, i), ((h37) this.p.b).c(), false);
            }
        }
    }

    @Override // e37
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final jia jiaVar = new jia(str, Bundle.EMPTY);
            h0(jiaVar, 0, new q47(jiaVar, bundle, resultReceiver) { // from class: h47
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // q47
                public final void a(x27 x27Var) {
                    a47 a47Var = r47.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    ku5 m = a47Var.m(x27Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new lo6(m, resultReceiver2, (byte) 17), jr3.a);
                    }
                }
            }, ((h37) this.p.b).c());
            return;
        }
        nja njaVar = this.j.j;
        njaVar.getClass();
        Bundle bundle2 = new Bundle();
        oja ojaVar = njaVar.a;
        bundle2.putInt(nja.b, 0);
        String str2 = nja.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(oja.f, ojaVar.a);
        bundle3.putInt(oja.g, 0);
        bundle3.putInt(oja.h, 1011001300);
        bundle3.putString(oja.i, ojaVar.b);
        bundle3.putString(oja.j, "");
        bundle3.putBinder(oja.l, ojaVar.c);
        bundle3.putParcelable(oja.k, null);
        bundle3.putBundle(oja.m, ojaVar.d);
        bundle3.putInt(oja.n, 10);
        MediaSession.Token token = ojaVar.e;
        if (token != null) {
            bundle3.putParcelable(oja.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final jo8 f0(fp8 fp8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        a94 U = fp8Var.U();
        boolean z = fp8Var.m0(16) && !fp8Var.P0();
        boolean z2 = U != null || gmc.d0(fp8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = a96.a;
            if (fp8Var.U() != null) {
                i = 7;
            } else {
                int h = fp8Var.h();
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
                        ei6.j(ms9.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        qo8 a = m4f.a(this.A, fp8Var.q());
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
        jo8 jo8Var = obj;
        if (!this.y.isEmpty() && np2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && np2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (fp8Var.m0(17)) {
            int l0 = fp8Var.l0();
            int i8 = a96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = fp8Var.e().a;
        float f2 = (fp8Var.k() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        hz6 S0 = fp8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long n = fp8Var.n();
            j6 = fp8Var.b0();
            j2 = n;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            np2 np2Var = (np2) this.x.get(i9);
            jia jiaVar = np2Var.a;
            Bundle bundle2 = np2Var.d;
            if (jiaVar != null) {
                Bundle bundle3 = jiaVar.c;
                String str3 = jiaVar.b;
                if (np2Var.f && jiaVar.a == 0) {
                    kia kiaVar = this.z;
                    if ((jiaVar != null && kiaVar.a.contains(jiaVar)) || (((i5 = np2Var.b) != -1 && a.a(i5)) || np2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            ei6.j("You must specify an action to build a CustomAction");
                            return jo8Var;
                        }
                        ei6.j("You must specify a name to build a CustomAction");
                        return jo8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = a96.a;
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
            str = jo8Var;
            i3 = 0;
        }
        return new jo8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // e37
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
        jia jiaVar = new jia(str, bundle);
        boolean i = np2.i(str);
        r37 r37Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(jiaVar, 0, new e47(this, jiaVar, bundle), ((h37) r37Var.b).c());
            return;
        }
        try {
            np2 c = np2.c(jiaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                zpd.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            jia jiaVar2 = c.a;
            if (jiaVar2 != null) {
                a7f.p(jiaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new e47(this, (rb9) obj), ((h37) r37Var.b).c());
                return;
            }
            a47 a47Var = this.j;
            a47Var.t();
            fp8 fp8Var = a47Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!fp8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new e47(this, (byte) 6), ((h37) r37Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new j47(this, c, objArr == true ? 1 : 0), ((h37) r37Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((hz6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            zpd.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(jiaVar.b), e);
        }
    }

    public final void g0(int i, q47 q47Var, s47 s47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (s47Var != null) {
            m0(new zm3(this, s47Var, i, q47Var, z));
            return;
        }
        zpd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // e37
    public final void h() {
        g0(12, new e47(this, (byte) 5), ((h37) this.p.b).c(), true);
    }

    public final void h0(final jia jiaVar, final int i, final q47 q47Var, final s47 s47Var) {
        if (s47Var != null) {
            m0(new Runnable() { // from class: i47
                @Override // java.lang.Runnable
                public final void run() {
                    final r47 r47Var = r47.this;
                    final jia jiaVar2 = jiaVar;
                    final char c = i;
                    final q47 q47Var2 = q47Var;
                    r47Var.j0(s47Var, new q47() { // from class: l47
                        @Override // q47
                        public final void a(x27 x27Var) {
                            q47 q47Var3 = q47Var2;
                            s37 s37Var = r47.this.g;
                            jia jiaVar3 = jiaVar2;
                            if (jiaVar3 != null) {
                                if (!s37Var.b0(x27Var, jiaVar3)) {
                                    return;
                                }
                            } else if (!s37Var.a0(x27Var, c)) {
                                return;
                            }
                            try {
                                q47Var3.a(x27Var);
                            } catch (RemoteException e) {
                                zpd.g("MediaSessionLegacyStub", "Exception in " + x27Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = jiaVar;
        if (jiaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        zpd.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // e37
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        s47 c = ((h37) this.p.b).c();
        c.getClass();
        x27 x27Var = new x27(c, 0, 0, false, null, Bundle.EMPTY);
        a47 a47Var = this.j;
        r47 r47Var = a47Var.h;
        Context context = a47Var.f;
        x37 x37Var = a47Var.d;
        KeyEvent a = tse.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            a47Var.t();
            a47Var.e.getClass();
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
            rn6 rn6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                rn6 rn6Var2 = x37Var.a;
                if (rn6Var2 != null) {
                    x37Var.removeCallbacks(rn6Var2);
                    rn6 rn6Var3 = x37Var.a;
                    x37Var.a = null;
                    rn6Var = rn6Var3;
                }
                if (rn6Var != null) {
                    gmc.X(x37Var, rn6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                rn6 rn6Var4 = x37Var.a;
                if (rn6Var4 != null) {
                    x37Var.removeCallbacks(rn6Var4);
                    rn6 rn6Var5 = x37Var.a;
                    x37Var.a = null;
                    rn6Var = rn6Var5;
                }
                if (rn6Var != null) {
                    gmc.X(x37Var, rn6Var);
                }
            } else {
                rn6 rn6Var6 = x37Var.a;
                if (rn6Var6 == null) {
                    rn6 rn6Var7 = new rn6((Object) x37Var, (Object) x27Var, (Object) a, (byte) 12);
                    x37Var.a = rn6Var7;
                    x37Var.postDelayed(rn6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (rn6Var6 != null) {
                    x37Var.removeCallbacks(rn6Var6);
                    x37Var.a = null;
                }
                z = true;
                if (!a47Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || a47Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    r47Var.S();
                    return true;
                }
            }
            z = false;
            if (!a47Var.x) {
            }
        }
        return false;
    }

    public final void j0(s47 s47Var, q47 q47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((h37) this.p.b).a.isActive()) {
            zpd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + s47Var.a.b);
            return;
        }
        x27 M = this.g.M(s47Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                q47Var.a(M);
                return;
            } catch (RemoteException e) {
                zpd.g("MediaSessionLegacyStub", "Exception in " + M, e);
                return;
            }
        }
        if (this.h.containsKey(s47Var)) {
            List list = (List) this.i.get(s47Var);
            list.getClass();
            list.add(q47Var);
            return;
        }
        p47 p47Var = new p47(s47Var);
        x27 x27Var = new x27(s47Var, 0, 0, this.k.E(s47Var), p47Var, Bundle.EMPTY);
        le6 l = this.j.l(x27Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(q47Var);
        this.i.put(s47Var, arrayList);
        l.b(new tw4((Object) l, (Object) new jp3(this, s47Var, p47Var, x27Var), (byte) 0), new wg2(this, (byte) 4));
    }

    @Override // e37
    public final void k() {
        g0(1, new e47(this, (byte) 12), ((h37) this.p.b).c(), true);
    }

    public final void k0(final hz6 hz6Var, final boolean z, final boolean z2) {
        g0(31, new q47() { // from class: c47
            @Override // q47
            public final void a(x27 x27Var) {
                r47 r47Var = r47.this;
                jka o = r47Var.j.o(x27Var, wu5.u(hz6Var), -1, -9223372036854775807L);
                a64 a64Var = new a64();
                a64Var.d = r47Var;
                a64Var.c = x27Var;
                a64Var.a = z;
                a64Var.b = z2;
                o.b(new tw4(o, a64Var, (byte) 0), new wg2(r47Var, (byte) 4));
            }
        }, ((h37) this.p.b).c(), false);
    }

    public final boolean l0() {
        a47 a47Var = this.j;
        a47Var.t();
        return this.A.a(17) && a47Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        gmc.X(this.j.l, runnable);
    }

    @Override // e37
    public final void n() {
        g0(1, new e47(this, (byte) 6), ((h37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        a47 a47Var = this.j;
        r37 r37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((h37) r37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", a47Var.b);
                intent.setComponent(componentName);
                ((h37) r37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(a47Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            a47Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        h37 h37Var = (h37) r37Var.b;
        MediaSession mediaSession = h37Var.a;
        h37Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                zpd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        h37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        wu5 wu5Var = this.y;
        kia kiaVar = this.z;
        qo8 qo8Var = this.A;
        String str = np2.h;
        tu5 tu5Var = new tu5(4);
        for (int i2 = 0; i2 < wu5Var.size(); i2++) {
            np2 np2Var = (np2) wu5Var.get(i2);
            jia jiaVar = np2Var.a;
            if ((jiaVar == null || !kiaVar.a.contains(jiaVar)) && ((i = np2Var.b) == -1 || !qo8Var.a(i))) {
                if (np2Var.f) {
                    np2Var = new np2(np2Var.a, np2Var.b, np2Var.c, new Bundle(np2Var.d), false, np2Var.e, np2Var.g);
                }
                tu5Var.c(np2Var);
            } else {
                tu5Var.c(np2Var);
            }
        }
        this.x = np2.f(tu5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((vkVar = this.o) != null && vkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !np2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !np2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || np2.b(2, this.x)) ? false : true);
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
        ((h37) this.p.b).a.setExtras(bundle);
    }

    @Override // e37
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(fp8 fp8Var) {
        m0(new m47(this, fp8Var, (byte) 1));
    }

    @Override // e37
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // e37
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // e37
    public final void w() {
        g0(2, new e47(this, (byte) 7), ((h37) this.p.b).c(), true);
    }

    @Override // e37
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
