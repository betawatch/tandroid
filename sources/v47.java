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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class v47 extends i37 {
    public static final int B;
    public uo8 A;
    public final w37 g;
    public final pt h;
    public final pt i;
    public final e47 j;
    public final zv9 k;
    public final j80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final v37 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public j80 u;
    public byte v;
    public final Bundle w;
    public zu5 x;
    public zu5 y;
    public oia z;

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
    public v47(e47 e47Var, Uri uri, Handler handler, Bundle bundle, ji9 ji9Var, ji9 ji9Var2, oia oiaVar, uo8 uo8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        v37 v37Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = e47Var;
        boolean z2 = true;
        this.s = true;
        this.x = ji9Var;
        this.y = ji9Var2;
        this.z = oiaVar;
        this.A = uo8Var;
        this.w = new Bundle(bundle2);
        this.h = new pt(0);
        this.i = new pt(0);
        Context context = e47Var.f;
        this.k = zv9.C(context);
        this.l = new j80(this);
        w37 w37Var = new w37(e47Var);
        this.g = w37Var;
        this.t = 300000;
        this.m = new d1(e47Var.l.getLooper(), w37Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = pmc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!ji9Var2.isEmpty()) {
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
                            lqd.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        String str4 = pmc.a;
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", e47Var.i});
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
                    v37Var = new v37(context, str, componentName2, pendingIntent, bundle3);
                    this.p = v37Var;
                    if (i >= 31 && componentName != null) {
                        fz.B(v37Var, componentName);
                    }
                    v37Var.P(this, handler);
                    this.o = z ? new vk(context, new f47(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!ji9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", e47Var.i});
        if (i >= 31) {
        }
        v37Var = new v37(context, str, componentName2, pendingIntent, bundle3);
        this.p = v37Var;
        if (i >= 31) {
            fz.B(v37Var, componentName);
        }
        v37Var.P(this, handler);
        this.o = z ? new vk(context, new f47(this, (byte) 0)) : null;
    }

    public static lz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        yy6 yy6Var = new yy6();
        if (str == null) {
            str = "";
        }
        yy6Var.a = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = uri;
        lp3Var.c = str2;
        lp3Var.d = bundle;
        yy6Var.i = new hz6(lp3Var);
        return yy6Var.a();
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

    @Override // i37
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // i37
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // i37
    public final void E(ty6 ty6Var) {
        if (ty6Var == null) {
            return;
        }
        g0(20, new n47(this, ty6Var, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void F() {
        g0(11, new i47(this, (byte) 4), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void G(long j) {
        g0(5, new h47(this, j, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new u47() { // from class: r47
            @Override // u47
            public final void a(b37 b37Var) {
                e47 e47Var = v47.this.j;
                e47Var.t();
                e47Var.t.c(f);
            }
        }, ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void K(xb9 xb9Var) {
        L(xb9Var);
    }

    @Override // i37
    public final void L(xb9 xb9Var) {
        vb9 c = d96.c(xb9Var);
        if (c != null) {
            h0(null, 40010, new i47(this, c), ((l37) this.p.b).c());
            return;
        }
        lqd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + xb9Var);
    }

    @Override // i37
    public final void M(int i) {
        g0(15, new k47(this, i, (byte) 0), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void P(int i) {
        g0(14, new k47(this, i, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void S() {
        e47 e47Var = this.j;
        e47Var.t();
        boolean m0 = e47Var.t.m0(9);
        v37 v37Var = this.p;
        if (m0) {
            g0(9, new i47(this, (byte) 10), ((l37) v37Var.b).c(), true);
        } else {
            g0(8, new i47(this, (byte) 11), ((l37) v37Var.b).c(), true);
        }
    }

    @Override // i37
    public final void V() {
        e47 e47Var = this.j;
        e47Var.t();
        boolean m0 = e47Var.t.m0(7);
        v37 v37Var = this.p;
        if (m0) {
            g0(7, new i47(this, (byte) 2), ((l37) v37Var.b).c(), true);
        } else {
            g0(6, new i47(this, (byte) 3), ((l37) v37Var.b).c(), true);
        }
    }

    @Override // i37
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new h47(this, j, (byte) 0), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void b0() {
        g0(3, new i47(this, (byte) 8), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void c(ty6 ty6Var) {
        if (ty6Var != null) {
            g0(20, new j47(this, ty6Var, -1), ((l37) this.p.b).c(), false);
        }
    }

    @Override // i37
    public final void d(ty6 ty6Var, int i) {
        if (ty6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new j47(this, ty6Var, i), ((l37) this.p.b).c(), false);
            }
        }
    }

    @Override // i37
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final nia niaVar = new nia(str, Bundle.EMPTY);
            h0(niaVar, 0, new u47(niaVar, bundle, resultReceiver) { // from class: l47
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // u47
                public final void a(b37 b37Var) {
                    e47 e47Var = v47.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    nu5 m = e47Var.m(b37Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new oo6(m, resultReceiver2, (byte) 17), mr3.a);
                    }
                }
            }, ((l37) this.p.b).c());
            return;
        }
        rja rjaVar = this.j.j;
        rjaVar.getClass();
        Bundle bundle2 = new Bundle();
        sja sjaVar = rjaVar.a;
        bundle2.putInt(rja.b, 0);
        String str2 = rja.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(sja.f, sjaVar.a);
        bundle3.putInt(sja.g, 0);
        bundle3.putInt(sja.h, 1011001300);
        bundle3.putString(sja.i, sjaVar.b);
        bundle3.putString(sja.j, "");
        bundle3.putBinder(sja.l, sjaVar.c);
        bundle3.putParcelable(sja.k, null);
        bundle3.putBundle(sja.m, sjaVar.d);
        bundle3.putInt(sja.n, 10);
        MediaSession.Token token = sjaVar.e;
        if (token != null) {
            bundle3.putParcelable(sja.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final no8 f0(jp8 jp8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        d94 U = jp8Var.U();
        boolean z = jp8Var.m0(16) && !jp8Var.P0();
        boolean z2 = U != null || pmc.d0(jp8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = d96.a;
            if (jp8Var.U() != null) {
                i = 7;
            } else {
                int h = jp8Var.h();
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
                        hi6.j(qs9.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        uo8 a = y4f.a(this.A, jp8Var.q());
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
        no8 no8Var = obj;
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
        if (jp8Var.m0(17)) {
            int l0 = jp8Var.l0();
            int i8 = d96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = jp8Var.e().a;
        float f2 = (jp8Var.k() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        lz6 S0 = jp8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long n = jp8Var.n();
            j6 = jp8Var.b0();
            j2 = n;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            np2 np2Var = (np2) this.x.get(i9);
            nia niaVar = np2Var.a;
            Bundle bundle2 = np2Var.d;
            if (niaVar != null) {
                Bundle bundle3 = niaVar.c;
                String str3 = niaVar.b;
                if (np2Var.f && niaVar.a == 0) {
                    oia oiaVar = this.z;
                    if ((niaVar != null && oiaVar.a.contains(niaVar)) || (((i5 = np2Var.b) != -1 && a.a(i5)) || np2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            hi6.j("You must specify an action to build a CustomAction");
                            return no8Var;
                        }
                        hi6.j("You must specify a name to build a CustomAction");
                        return no8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = d96.a;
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
            str = no8Var;
            i3 = 0;
        }
        return new no8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // i37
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
        nia niaVar = new nia(str, bundle);
        boolean i = np2.i(str);
        v37 v37Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(niaVar, 0, new i47(this, niaVar, bundle), ((l37) v37Var.b).c());
            return;
        }
        try {
            np2 c = np2.c(niaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                lqd.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            nia niaVar2 = c.a;
            if (niaVar2 != null) {
                m7f.p(niaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new i47(this, (vb9) obj), ((l37) v37Var.b).c());
                return;
            }
            e47 e47Var = this.j;
            e47Var.t();
            jp8 jp8Var = e47Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!jp8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new i47(this, (byte) 6), ((l37) v37Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new n47(this, c, objArr == true ? 1 : 0), ((l37) v37Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((lz6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            lqd.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(niaVar.b), e);
        }
    }

    public final void g0(int i, u47 u47Var, w47 w47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (w47Var != null) {
            m0(new zm3(this, w47Var, i, u47Var, z));
            return;
        }
        lqd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // i37
    public final void h() {
        g0(12, new i47(this, (byte) 5), ((l37) this.p.b).c(), true);
    }

    public final void h0(final nia niaVar, final int i, final u47 u47Var, final w47 w47Var) {
        if (w47Var != null) {
            m0(new Runnable() { // from class: m47
                @Override // java.lang.Runnable
                public final void run() {
                    final v47 v47Var = v47.this;
                    final nia niaVar2 = niaVar;
                    final char c = i;
                    final u47 u47Var2 = u47Var;
                    v47Var.j0(w47Var, new u47() { // from class: p47
                        @Override // u47
                        public final void a(b37 b37Var) {
                            u47 u47Var3 = u47Var2;
                            w37 w37Var = v47.this.g;
                            nia niaVar3 = niaVar2;
                            if (niaVar3 != null) {
                                if (!w37Var.b0(b37Var, niaVar3)) {
                                    return;
                                }
                            } else if (!w37Var.a0(b37Var, c)) {
                                return;
                            }
                            try {
                                u47Var3.a(b37Var);
                            } catch (RemoteException e) {
                                lqd.g("MediaSessionLegacyStub", "Exception in " + b37Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = niaVar;
        if (niaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        lqd.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // i37
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        w47 c = ((l37) this.p.b).c();
        c.getClass();
        b37 b37Var = new b37(c, 0, 0, false, null, Bundle.EMPTY);
        e47 e47Var = this.j;
        v47 v47Var = e47Var.h;
        Context context = e47Var.f;
        b47 b47Var = e47Var.d;
        KeyEvent a = fte.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            e47Var.t();
            e47Var.e.getClass();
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
            un6 un6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                un6 un6Var2 = b47Var.a;
                if (un6Var2 != null) {
                    b47Var.removeCallbacks(un6Var2);
                    un6 un6Var3 = b47Var.a;
                    b47Var.a = null;
                    un6Var = un6Var3;
                }
                if (un6Var != null) {
                    pmc.X(b47Var, un6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                un6 un6Var4 = b47Var.a;
                if (un6Var4 != null) {
                    b47Var.removeCallbacks(un6Var4);
                    un6 un6Var5 = b47Var.a;
                    b47Var.a = null;
                    un6Var = un6Var5;
                }
                if (un6Var != null) {
                    pmc.X(b47Var, un6Var);
                }
            } else {
                un6 un6Var6 = b47Var.a;
                if (un6Var6 == null) {
                    un6 un6Var7 = new un6((Object) b47Var, (Object) b37Var, (Object) a, (byte) 12);
                    b47Var.a = un6Var7;
                    b47Var.postDelayed(un6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (un6Var6 != null) {
                    b47Var.removeCallbacks(un6Var6);
                    b47Var.a = null;
                }
                z = true;
                if (!e47Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || e47Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    v47Var.S();
                    return true;
                }
            }
            z = false;
            if (!e47Var.x) {
            }
        }
        return false;
    }

    public final void j0(w47 w47Var, u47 u47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((l37) this.p.b).a.isActive()) {
            lqd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + w47Var.a.b);
            return;
        }
        b37 M = this.g.M(w47Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                u47Var.a(M);
                return;
            } catch (RemoteException e) {
                lqd.g("MediaSessionLegacyStub", "Exception in " + M, e);
                return;
            }
        }
        if (this.h.containsKey(w47Var)) {
            List list = (List) this.i.get(w47Var);
            list.getClass();
            list.add(u47Var);
            return;
        }
        t47 t47Var = new t47(w47Var);
        b37 b37Var = new b37(w47Var, 0, 0, this.k.F(w47Var), t47Var, Bundle.EMPTY);
        oe6 l = this.j.l(b37Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(u47Var);
        this.i.put(w47Var, arrayList);
        l.b(new ww4((Object) l, (Object) new lp3(this, w47Var, t47Var, b37Var), (byte) 0), new wg2(this, (byte) 4));
    }

    @Override // i37
    public final void k() {
        g0(1, new i47(this, (byte) 12), ((l37) this.p.b).c(), true);
    }

    public final void k0(final lz6 lz6Var, final boolean z, final boolean z2) {
        g0(31, new u47() { // from class: g47
            @Override // u47
            public final void a(b37 b37Var) {
                v47 v47Var = v47.this;
                nka o = v47Var.j.o(b37Var, zu5.u(lz6Var), -1, -9223372036854775807L);
                d64 d64Var = new d64();
                d64Var.d = v47Var;
                d64Var.c = b37Var;
                d64Var.a = z;
                d64Var.b = z2;
                o.b(new ww4(o, d64Var, (byte) 0), new wg2(v47Var, (byte) 4));
            }
        }, ((l37) this.p.b).c(), false);
    }

    public final boolean l0() {
        e47 e47Var = this.j;
        e47Var.t();
        return this.A.a(17) && e47Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        pmc.X(this.j.l, runnable);
    }

    @Override // i37
    public final void n() {
        g0(1, new i47(this, (byte) 6), ((l37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        e47 e47Var = this.j;
        v37 v37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((l37) v37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", e47Var.b);
                intent.setComponent(componentName);
                ((l37) v37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(e47Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            e47Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        l37 l37Var = (l37) v37Var.b;
        MediaSession mediaSession = l37Var.a;
        l37Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                lqd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        l37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        zu5 zu5Var = this.y;
        oia oiaVar = this.z;
        uo8 uo8Var = this.A;
        String str = np2.h;
        wu5 wu5Var = new wu5(4);
        for (int i2 = 0; i2 < zu5Var.size(); i2++) {
            np2 np2Var = (np2) zu5Var.get(i2);
            nia niaVar = np2Var.a;
            if ((niaVar == null || !oiaVar.a.contains(niaVar)) && ((i = np2Var.b) == -1 || !uo8Var.a(i))) {
                if (np2Var.f) {
                    np2Var = new np2(np2Var.a, np2Var.b, np2Var.c, new Bundle(np2Var.d), false, np2Var.e, np2Var.g);
                }
                wu5Var.c(np2Var);
            } else {
                wu5Var.c(np2Var);
            }
        }
        this.x = np2.f(wu5Var.f());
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
        ((l37) this.p.b).a.setExtras(bundle);
    }

    @Override // i37
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(jp8 jp8Var) {
        m0(new q47(this, jp8Var, (byte) 1));
    }

    @Override // i37
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // i37
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // i37
    public final void w() {
        g0(2, new i47(this, (byte) 7), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
