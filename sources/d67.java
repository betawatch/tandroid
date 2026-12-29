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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d67 extends p47 {
    public static final int B;
    public dq8 A;
    public final cl2 g;
    public final bu h;
    public final bu i;
    public final l57 j;
    public final sw9 k;
    public final c90 l;
    public final c1 m;
    public final boolean n;
    public final hl o;
    public final c57 p;
    public final gl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public c90 u;
    public byte v;
    public final Bundle w;
    public fv5 x;
    public fv5 y;
    public ija z;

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
    public d67(l57 l57Var, Uri uri, Handler handler, Bundle bundle, gj9 gj9Var, gj9 gj9Var2, ija ijaVar, dq8 dq8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        c57 c57Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = l57Var;
        boolean z2 = true;
        this.s = true;
        this.x = gj9Var;
        this.y = gj9Var2;
        this.z = ijaVar;
        this.A = dq8Var;
        this.w = new Bundle(bundle2);
        this.h = new bu(0);
        this.i = new bu(0);
        Context context = l57Var.f;
        this.k = sw9.J0(context);
        this.l = new c90(this);
        cl2 cl2Var = new cl2(l57Var);
        this.g = cl2Var;
        this.t = 300000;
        this.m = new c1(l57Var.l.getLooper(), cl2Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = lbf.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!gj9Var2.isEmpty()) {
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
                            tgg.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        gl glVar = new gl(this, (byte) 9);
                        this.q = glVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = lbf.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(glVar, intentFilter);
                        } else {
                            context.registerReceiver(glVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", l57Var.i});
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
                    c57Var = new c57(context, str, componentName2, pendingIntent, bundle3);
                    this.p = c57Var;
                    if (i >= 31 && componentName != null) {
                        vz.C(c57Var, componentName);
                    }
                    c57Var.H(this, handler);
                    this.o = z ? new hl(context, new m57(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!gj9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", l57Var.i});
        if (i >= 31) {
        }
        c57Var = new c57(context, str, componentName2, pendingIntent, bundle3);
        this.p = c57Var;
        if (i >= 31) {
            vz.C(c57Var, componentName);
        }
        c57Var.H(this, handler);
        this.o = z ? new hl(context, new m57(this, (byte) 0)) : null;
    }

    public static u07 e0(String str, Uri uri, String str2, Bundle bundle) {
        h07 h07Var = new h07();
        if (str == null) {
            str = "";
        }
        h07Var.b = str;
        cl2 cl2Var = new cl2((byte) 26, false);
        cl2Var.b = uri;
        cl2Var.c = str2;
        cl2Var.d = bundle;
        h07Var.m = new q07(cl2Var);
        return h07Var.a();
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

    @Override // p47
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // p47
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // p47
    public final void E(c07 c07Var) {
        if (c07Var == null) {
            return;
        }
        g0(20, new u57(this, c07Var, (byte) 1), ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void F() {
        g0(11, new p57(this, (byte) 4), ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void G(long j) {
        g0(5, new o57(this, j, (byte) 1), ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new c67() { // from class: z57
            @Override // c67
            public final void a(j47 j47Var) {
                l57 l57Var = d67.this.j;
                l57Var.t();
                l57Var.t.e(f);
            }
        }, ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void K(cd9 cd9Var) {
        L(cd9Var);
    }

    @Override // p47
    public final void L(cd9 cd9Var) {
        ad9 c = m96.c(cd9Var);
        if (c != null) {
            h0(null, 40010, new p57(this, c), ((s47) this.p.b).c());
            return;
        }
        tgg.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + cd9Var);
    }

    @Override // p47
    public final void M(int i) {
        g0(15, new r57(this, i, (byte) 0), ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void P(int i) {
        g0(14, new r57(this, i, (byte) 1), ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void S() {
        l57 l57Var = this.j;
        l57Var.t();
        boolean m0 = l57Var.t.m0(9);
        c57 c57Var = this.p;
        if (m0) {
            g0(9, new p57(this, (byte) 10), ((s47) c57Var.b).c(), true);
        } else {
            g0(8, new p57(this, (byte) 11), ((s47) c57Var.b).c(), true);
        }
    }

    @Override // p47
    public final void V() {
        l57 l57Var = this.j;
        l57Var.t();
        boolean m0 = l57Var.t.m0(7);
        c57 c57Var = this.p;
        if (m0) {
            g0(7, new p57(this, (byte) 2), ((s47) c57Var.b).c(), true);
        } else {
            g0(6, new p57(this, (byte) 3), ((s47) c57Var.b).c(), true);
        }
    }

    @Override // p47
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new o57(this, j, (byte) 0), ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void b0() {
        g0(3, new p57(this, (byte) 8), ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void c(c07 c07Var) {
        if (c07Var != null) {
            g0(20, new q57(this, c07Var, -1), ((s47) this.p.b).c(), false);
        }
    }

    @Override // p47
    public final void d(c07 c07Var, int i) {
        if (c07Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new q57(this, c07Var, i), ((s47) this.p.b).c(), false);
            }
        }
    }

    @Override // p47
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final hja hjaVar = new hja(str, Bundle.EMPTY);
            h0(hjaVar, 0, new c67(hjaVar, bundle, resultReceiver) { // from class: s57
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // c67
                public final void a(j47 j47Var) {
                    l57 l57Var = d67.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    uu5 m = l57Var.m(j47Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new y57(m, resultReceiver2, (byte) 0), cs3.a);
                    }
                }
            }, ((s47) this.p.b).c());
            return;
        }
        kka kkaVar = this.j.j;
        kkaVar.getClass();
        Bundle bundle2 = new Bundle();
        lka lkaVar = kkaVar.a;
        bundle2.putInt(kka.b, 0);
        String str2 = kka.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(lka.f, lkaVar.a);
        bundle3.putInt(lka.g, 0);
        bundle3.putInt(lka.h, 1011001300);
        bundle3.putString(lka.i, lkaVar.b);
        bundle3.putString(lka.j, "");
        bundle3.putBinder(lka.l, lkaVar.c);
        bundle3.putParcelable(lka.k, null);
        bundle3.putBundle(lka.m, lkaVar.d);
        bundle3.putInt(lka.n, 10);
        MediaSession.Token token = lkaVar.e;
        if (token != null) {
            bundle3.putParcelable(lka.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final vp8 f0(sq8 sq8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        o94 U = sq8Var.U();
        boolean z = sq8Var.m0(16) && !sq8Var.P0();
        boolean z2 = U != null || lbf.i0(sq8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = m96.a;
            if (sq8Var.U() != null) {
                i = 7;
            } else {
                int h = sq8Var.h();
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
                        ej6.j(mob.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        dq8 a = wvh.a(this.A, sq8Var.q());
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
        vp8 vp8Var = obj;
        if (!this.y.isEmpty() && yo2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && yo2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (sq8Var.m0(17)) {
            int l0 = sq8Var.l0();
            int i8 = m96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = sq8Var.j().a;
        float f2 = (sq8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        u07 S0 = sq8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = sq8Var.k();
            j6 = sq8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            yo2 yo2Var = (yo2) this.x.get(i9);
            hja hjaVar = yo2Var.a;
            Bundle bundle2 = yo2Var.d;
            if (hjaVar != null) {
                Bundle bundle3 = hjaVar.c;
                String str3 = hjaVar.b;
                if (yo2Var.f && hjaVar.a == 0) {
                    ija ijaVar = this.z;
                    if ((hjaVar != null && ijaVar.a.contains(hjaVar)) || (((i5 = yo2Var.b) != -1 && a.a(i5)) || yo2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            ej6.j("You must specify an action to build a CustomAction");
                            return vp8Var;
                        }
                        ej6.j("You must specify a name to build a CustomAction");
                        return vp8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = m96.a;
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
            str = vp8Var;
            i3 = 0;
        }
        return new vp8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // p47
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
        hja hjaVar = new hja(str, bundle);
        boolean i = yo2.i(str);
        c57 c57Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(hjaVar, 0, new p57(this, hjaVar, bundle), ((s47) c57Var.b).c());
            return;
        }
        try {
            yo2 c = yo2.c(hjaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                tgg.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            hja hjaVar2 = c.a;
            if (hjaVar2 != null) {
                wyh.q(hjaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new p57(this, (ad9) obj), ((s47) c57Var.b).c());
                return;
            }
            l57 l57Var = this.j;
            l57Var.t();
            sq8 sq8Var = l57Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!sq8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new p57(this, (byte) 6), ((s47) c57Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new u57(this, c, objArr == true ? 1 : 0), ((s47) c57Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((u07) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            tgg.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(hjaVar.b), e);
        }
    }

    public final void g0(int i, c67 c67Var, e67 e67Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (e67Var != null) {
            m0(new nn3(this, e67Var, i, c67Var, z));
            return;
        }
        tgg.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // p47
    public final void h() {
        g0(12, new p57(this, (byte) 5), ((s47) this.p.b).c(), true);
    }

    public final void h0(final hja hjaVar, final int i, final c67 c67Var, final e67 e67Var) {
        if (e67Var != null) {
            m0(new Runnable() { // from class: t57
                @Override // java.lang.Runnable
                public final void run() {
                    final d67 d67Var = d67.this;
                    final hja hjaVar2 = hjaVar;
                    final char c = i;
                    final c67 c67Var2 = c67Var;
                    d67Var.j0(e67Var, new c67() { // from class: w57
                        @Override // c67
                        public final void a(j47 j47Var) {
                            c67 c67Var3 = c67Var2;
                            cl2 cl2Var = d67.this.g;
                            hja hjaVar3 = hjaVar2;
                            if (hjaVar3 != null) {
                                if (!cl2Var.E(j47Var, hjaVar3)) {
                                    return;
                                }
                            } else if (!cl2Var.D(j47Var, c)) {
                                return;
                            }
                            try {
                                c67Var3.a(j47Var);
                            } catch (RemoteException e) {
                                tgg.h("MediaSessionLegacyStub", "Exception in " + j47Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = hjaVar;
        if (hjaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        tgg.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // p47
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        e67 c = ((s47) this.p.b).c();
        c.getClass();
        j47 j47Var = new j47(c, 0, 0, false, null, Bundle.EMPTY);
        l57 l57Var = this.j;
        d67 d67Var = l57Var.h;
        Context context = l57Var.f;
        i57 i57Var = l57Var.d;
        KeyEvent a = lkh.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            l57Var.t();
            l57Var.e.getClass();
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
                un6 un6Var2 = i57Var.a;
                if (un6Var2 != null) {
                    i57Var.removeCallbacks(un6Var2);
                    un6 un6Var3 = i57Var.a;
                    i57Var.a = null;
                    un6Var = un6Var3;
                }
                if (un6Var != null) {
                    lbf.c0(i57Var, un6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                un6 un6Var4 = i57Var.a;
                if (un6Var4 != null) {
                    i57Var.removeCallbacks(un6Var4);
                    un6 un6Var5 = i57Var.a;
                    i57Var.a = null;
                    un6Var = un6Var5;
                }
                if (un6Var != null) {
                    lbf.c0(i57Var, un6Var);
                }
            } else {
                un6 un6Var6 = i57Var.a;
                if (un6Var6 == null) {
                    un6 un6Var7 = new un6(i57Var, j47Var, a, (byte) 17);
                    i57Var.a = un6Var7;
                    i57Var.postDelayed(un6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (un6Var6 != null) {
                    i57Var.removeCallbacks(un6Var6);
                    i57Var.a = null;
                }
                z = true;
                if (!l57Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || l57Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    d67Var.S();
                    return true;
                }
            }
            z = false;
            if (!l57Var.x) {
            }
        }
        return false;
    }

    public final void j0(e67 e67Var, c67 c67Var) {
        if (this.j.i()) {
            return;
        }
        if (!((s47) this.p.b).a.isActive()) {
            tgg.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + e67Var.a.b);
            return;
        }
        j47 u = this.g.u(e67Var);
        if (u != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, u);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, u), j);
            try {
                c67Var.a(u);
                return;
            } catch (RemoteException e) {
                tgg.h("MediaSessionLegacyStub", "Exception in " + u, e);
                return;
            }
        }
        if (this.h.containsKey(e67Var)) {
            List list = (List) this.i.get(e67Var);
            list.getClass();
            list.add(c67Var);
            return;
        }
        b67 b67Var = new b67(e67Var);
        j47 j47Var = new j47(e67Var, 0, 0, this.k.K0(e67Var), b67Var, Bundle.EMPTY);
        we6 l = this.j.l(j47Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c67Var);
        this.i.put(e67Var, arrayList);
        l.b(new ay4((Object) l, (Object) new cl2(this, e67Var, b67Var, j47Var), (byte) 0), new jg2(this, (byte) 3));
    }

    @Override // p47
    public final void k() {
        g0(1, new p57(this, (byte) 12), ((s47) this.p.b).c(), true);
    }

    public final void k0(final u07 u07Var, final boolean z, final boolean z2) {
        g0(31, new c67() { // from class: n57
            @Override // c67
            public final void a(j47 j47Var) {
                d67 d67Var = d67.this;
                hla o = d67Var.j.o(j47Var, fv5.u(u07Var), -1, -9223372036854775807L);
                i64 i64Var = new i64(d67Var, j47Var, z, z2);
                o.b(new ay4(o, i64Var, (byte) 0), new jg2(d67Var, (byte) 3));
            }
        }, ((s47) this.p.b).c(), false);
    }

    public final boolean l0() {
        l57 l57Var = this.j;
        l57Var.t();
        return this.A.a(17) && l57Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        lbf.c0(this.j.l, runnable);
    }

    @Override // p47
    public final void n() {
        g0(1, new p57(this, (byte) 6), ((s47) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        l57 l57Var = this.j;
        c57 c57Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((s47) c57Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", l57Var.b);
                intent.setComponent(componentName);
                ((s47) c57Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(l57Var.f, 0, intent, B));
            }
        }
        gl glVar = this.q;
        if (glVar != null) {
            l57Var.f.unregisterReceiver(glVar);
        }
        hl hlVar = this.o;
        if (hlVar != null && !hlVar.f.getAndSet(true)) {
            hlVar.c.execute(new fl(hlVar, (byte) 0));
        }
        s47 s47Var = (s47) c57Var.b;
        MediaSession mediaSession = s47Var.a;
        s47Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                tgg.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        s47Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        hl hlVar;
        int i;
        fv5 fv5Var = this.y;
        ija ijaVar = this.z;
        dq8 dq8Var = this.A;
        String str = yo2.h;
        dv5 dv5Var = new dv5(4);
        for (int i2 = 0; i2 < fv5Var.size(); i2++) {
            yo2 yo2Var = (yo2) fv5Var.get(i2);
            hja hjaVar = yo2Var.a;
            if ((hjaVar == null || !ijaVar.a.contains(hjaVar)) && ((i = yo2Var.b) == -1 || !dq8Var.a(i))) {
                if (yo2Var.f) {
                    yo2Var = new yo2(yo2Var.a, yo2Var.b, yo2Var.c, new Bundle(yo2Var.d), false, yo2Var.e, yo2Var.g);
                }
                dv5Var.c(yo2Var);
            } else {
                dv5Var.c(yo2Var);
            }
        }
        this.x = yo2.f(dv5Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((hlVar = this.o) != null && hlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !yo2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !yo2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || yo2.b(2, this.x)) ? false : true);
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
        ((s47) this.p.b).a.setExtras(bundle);
    }

    @Override // p47
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(sq8 sq8Var) {
        m0(new x57(this, sq8Var, (byte) 1));
    }

    @Override // p47
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // p47
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // p47
    public final void w() {
        g0(2, new p57(this, (byte) 7), ((s47) this.p.b).c(), true);
    }

    @Override // p47
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
