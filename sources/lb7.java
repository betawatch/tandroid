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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lb7 extends y97 {
    public static final int B;
    public aw8 A;
    public final ma7 g;
    public final ru h;
    public final ru i;
    public final ta7 j;
    public final m3a k;
    public final u90 l;
    public final c1 m;
    public final boolean n;
    public final wl o;
    public final la7 p;
    public final vl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public u90 u;
    public byte v;
    public final Bundle w;
    public x06 x;
    public x06 y;
    public era z;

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
    public lb7(ta7 ta7Var, Uri uri, Handler handler, Bundle bundle, zp9 zp9Var, zp9 zp9Var2, era eraVar, aw8 aw8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        la7 la7Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = ta7Var;
        boolean z2 = true;
        this.s = true;
        this.x = zp9Var;
        this.y = zp9Var2;
        this.z = eraVar;
        this.A = aw8Var;
        this.w = new Bundle(bundle2);
        this.h = new ru(0);
        this.i = new ru(0);
        Context context = ta7Var.f;
        this.k = m3a.W(context);
        this.l = new u90(this);
        ma7 ma7Var = new ma7(ta7Var);
        this.g = ma7Var;
        this.t = 300000;
        this.m = new c1(ta7Var.l.getLooper(), ma7Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = swc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!zp9Var2.isEmpty()) {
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
                            b2e.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        vl vlVar = new vl(this, (byte) 9);
                        this.q = vlVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = swc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(vlVar, intentFilter);
                        } else {
                            context.registerReceiver(vlVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", ta7Var.i});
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
                    la7Var = new la7(context, str, componentName2, pendingIntent, bundle3);
                    this.p = la7Var;
                    if (i >= 31 && componentName != null) {
                        m00.C(la7Var, componentName);
                    }
                    la7Var.N(this, handler);
                    this.o = z ? new wl(context, new ua7(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!zp9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", ta7Var.i});
        if (i >= 31) {
        }
        la7Var = new la7(context, str, componentName2, pendingIntent, bundle3);
        this.p = la7Var;
        if (i >= 31) {
            m00.C(la7Var, componentName);
        }
        la7Var.N(this, handler);
        this.o = z ? new wl(context, new ua7(this, (byte) 0)) : null;
    }

    public static d67 e0(String str, Uri uri, String str2, Bundle bundle) {
        q57 q57Var = new q57();
        if (str == null) {
            str = "";
        }
        q57Var.b = str;
        z63 z63Var = new z63((byte) 22, false);
        z63Var.b = uri;
        z63Var.c = str2;
        z63Var.d = bundle;
        q57Var.m = new z57(z63Var);
        return q57Var.a();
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

    @Override // y97
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // y97
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // y97
    public final void E(l57 l57Var) {
        if (l57Var == null) {
            return;
        }
        g0(20, new cb7(this, l57Var, (byte) 1), ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void F() {
        g0(11, new xa7(this, (byte) 4), ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void G(long j) {
        g0(5, new wa7(this, j, (byte) 1), ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new kb7() { // from class: gb7
            @Override // kb7
            public final void a(s97 s97Var) {
                ta7 ta7Var = lb7.this.j;
                ta7Var.t();
                ta7Var.t.e(f);
            }
        }, ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void K(pj9 pj9Var) {
        L(pj9Var);
    }

    @Override // y97
    public final void L(pj9 pj9Var) {
        nj9 c = pf6.c(pj9Var);
        if (c != null) {
            h0(null, 40010, new xa7(this, c), ((ba7) this.p.b).c());
            return;
        }
        b2e.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + pj9Var);
    }

    @Override // y97
    public final void M(int i) {
        g0(15, new za7(this, i, (byte) 0), ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void P(int i) {
        g0(14, new za7(this, i, (byte) 1), ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void S() {
        ta7 ta7Var = this.j;
        ta7Var.t();
        boolean m0 = ta7Var.t.m0(9);
        la7 la7Var = this.p;
        if (m0) {
            g0(9, new xa7(this, (byte) 10), ((ba7) la7Var.b).c(), true);
        } else {
            g0(8, new xa7(this, (byte) 11), ((ba7) la7Var.b).c(), true);
        }
    }

    @Override // y97
    public final void V() {
        ta7 ta7Var = this.j;
        ta7Var.t();
        boolean m0 = ta7Var.t.m0(7);
        la7 la7Var = this.p;
        if (m0) {
            g0(7, new xa7(this, (byte) 2), ((ba7) la7Var.b).c(), true);
        } else {
            g0(6, new xa7(this, (byte) 3), ((ba7) la7Var.b).c(), true);
        }
    }

    @Override // y97
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new wa7(this, j, (byte) 0), ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void b0() {
        g0(3, new xa7(this, (byte) 8), ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void c(l57 l57Var) {
        if (l57Var != null) {
            g0(20, new ya7(this, l57Var, -1), ((ba7) this.p.b).c(), false);
        }
    }

    @Override // y97
    public final void d(l57 l57Var, int i) {
        if (l57Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new ya7(this, l57Var, i), ((ba7) this.p.b).c(), false);
            }
        }
    }

    @Override // y97
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final dra draVar = new dra(str, Bundle.EMPTY);
            h0(draVar, 0, new kb7(draVar, bundle, resultReceiver) { // from class: ab7
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // kb7
                public final void a(s97 s97Var) {
                    ta7 ta7Var = lb7.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    m06 m = ta7Var.m(s97Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new ht6(m, resultReceiver2, (byte) 27), gv3.a);
                    }
                }
            }, ((ba7) this.p.b).c());
            return;
        }
        gsa gsaVar = this.j.j;
        gsaVar.getClass();
        Bundle bundle2 = new Bundle();
        hsa hsaVar = gsaVar.a;
        bundle2.putInt(gsa.b, 0);
        String str2 = gsa.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(hsa.f, hsaVar.a);
        bundle3.putInt(hsa.g, 0);
        bundle3.putInt(hsa.h, 1011001300);
        bundle3.putString(hsa.i, hsaVar.b);
        bundle3.putString(hsa.j, "");
        bundle3.putBinder(hsa.l, hsaVar.c);
        bundle3.putParcelable(hsa.k, null);
        bundle3.putBundle(hsa.m, hsaVar.d);
        bundle3.putInt(hsa.n, 10);
        MediaSession.Token token = hsaVar.e;
        if (token != null) {
            bundle3.putParcelable(hsa.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final sv8 f0(pw8 pw8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        hd4 U = pw8Var.U();
        boolean z = pw8Var.m0(16) && !pw8Var.P0();
        boolean z2 = U != null || swc.i0(pw8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = pf6.a;
            if (pw8Var.U() != null) {
                i = 7;
            } else {
                int h = pw8Var.h();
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
                        to6.k(bxb.i(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        aw8 a = wgf.a(this.A, pw8Var.q());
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
        sv8 sv8Var = obj;
        if (!this.y.isEmpty() && sr2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && sr2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (pw8Var.m0(17)) {
            int l0 = pw8Var.l0();
            int i8 = pf6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = pw8Var.j().a;
        float f2 = (pw8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        d67 S0 = pw8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = pw8Var.k();
            j6 = pw8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            sr2 sr2Var = (sr2) this.x.get(i9);
            dra draVar = sr2Var.a;
            Bundle bundle2 = sr2Var.d;
            if (draVar != null) {
                Bundle bundle3 = draVar.c;
                String str3 = draVar.b;
                if (sr2Var.f && draVar.a == 0) {
                    era eraVar = this.z;
                    if ((draVar != null && eraVar.a.contains(draVar)) || (((i5 = sr2Var.b) != -1 && a.a(i5)) || sr2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            to6.k("You must specify an action to build a CustomAction");
                            return sv8Var;
                        }
                        to6.k("You must specify a name to build a CustomAction");
                        return sv8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = pf6.a;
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
            str = sv8Var;
            i3 = 0;
        }
        return new sv8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // y97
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
        dra draVar = new dra(str, bundle);
        boolean i = sr2.i(str);
        la7 la7Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(draVar, 0, new xa7(this, draVar, bundle), ((ba7) la7Var.b).c());
            return;
        }
        try {
            sr2 c = sr2.c(draVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                b2e.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            dra draVar2 = c.a;
            if (draVar2 != null) {
                tjf.q(draVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new xa7(this, (nj9) obj), ((ba7) la7Var.b).c());
                return;
            }
            ta7 ta7Var = this.j;
            ta7Var.t();
            pw8 pw8Var = ta7Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!pw8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new xa7(this, (byte) 6), ((ba7) la7Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new cb7(this, c, objArr == true ? 1 : 0), ((ba7) la7Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((d67) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            b2e.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(draVar.b), e);
        }
    }

    public final void g0(int i, kb7 kb7Var, mb7 mb7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (mb7Var != null) {
            m0(new rq3(this, mb7Var, i, kb7Var, z));
            return;
        }
        b2e.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // y97
    public final void h() {
        g0(12, new xa7(this, (byte) 5), ((ba7) this.p.b).c(), true);
    }

    public final void h0(final dra draVar, final int i, final kb7 kb7Var, final mb7 mb7Var) {
        if (mb7Var != null) {
            m0(new Runnable() { // from class: bb7
                @Override // java.lang.Runnable
                public final void run() {
                    final lb7 lb7Var = lb7.this;
                    final dra draVar2 = draVar;
                    final char c = i;
                    final kb7 kb7Var2 = kb7Var;
                    lb7Var.j0(mb7Var, new kb7() { // from class: eb7
                        @Override // kb7
                        public final void a(s97 s97Var) {
                            kb7 kb7Var3 = kb7Var2;
                            ma7 ma7Var = lb7.this.g;
                            dra draVar3 = draVar2;
                            if (draVar3 != null) {
                                if (!ma7Var.h0(s97Var, draVar3)) {
                                    return;
                                }
                            } else if (!ma7Var.f0(s97Var, c)) {
                                return;
                            }
                            try {
                                kb7Var3.a(s97Var);
                            } catch (RemoteException e) {
                                b2e.h("MediaSessionLegacyStub", "Exception in " + s97Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = draVar;
        if (draVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        b2e.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // y97
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        mb7 c = ((ba7) this.p.b).c();
        c.getClass();
        s97 s97Var = new s97(c, 0, 0, false, null, Bundle.EMPTY);
        ta7 ta7Var = this.j;
        lb7 lb7Var = ta7Var.h;
        Context context = ta7Var.f;
        qa7 qa7Var = ta7Var.d;
        KeyEvent a = j5f.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            ta7Var.t();
            ta7Var.e.getClass();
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
            vt6 vt6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                vt6 vt6Var2 = qa7Var.a;
                if (vt6Var2 != null) {
                    qa7Var.removeCallbacks(vt6Var2);
                    vt6 vt6Var3 = qa7Var.a;
                    qa7Var.a = null;
                    vt6Var = vt6Var3;
                }
                if (vt6Var != null) {
                    swc.c0(qa7Var, vt6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                vt6 vt6Var4 = qa7Var.a;
                if (vt6Var4 != null) {
                    qa7Var.removeCallbacks(vt6Var4);
                    vt6 vt6Var5 = qa7Var.a;
                    qa7Var.a = null;
                    vt6Var = vt6Var5;
                }
                if (vt6Var != null) {
                    swc.c0(qa7Var, vt6Var);
                }
            } else {
                vt6 vt6Var6 = qa7Var.a;
                if (vt6Var6 == null) {
                    vt6 vt6Var7 = new vt6((Object) qa7Var, (Object) s97Var, (Object) a, (byte) 16);
                    qa7Var.a = vt6Var7;
                    qa7Var.postDelayed(vt6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (vt6Var6 != null) {
                    qa7Var.removeCallbacks(vt6Var6);
                    qa7Var.a = null;
                }
                z = true;
                if (!ta7Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || ta7Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    lb7Var.S();
                    return true;
                }
            }
            z = false;
            if (!ta7Var.x) {
            }
        }
        return false;
    }

    public final void j0(mb7 mb7Var, kb7 kb7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((ba7) this.p.b).a.isActive()) {
            b2e.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + mb7Var.a.b);
            return;
        }
        s97 R = this.g.R(mb7Var);
        if (R != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, R);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, R), j);
            try {
                kb7Var.a(R);
                return;
            } catch (RemoteException e) {
                b2e.h("MediaSessionLegacyStub", "Exception in " + R, e);
                return;
            }
        }
        if (this.h.containsKey(mb7Var)) {
            List list = (List) this.i.get(mb7Var);
            list.getClass();
            list.add(kb7Var);
            return;
        }
        ib7 ib7Var = new ib7(mb7Var);
        s97 s97Var = new s97(mb7Var, 0, 0, this.k.X(mb7Var), ib7Var, Bundle.EMPTY);
        bl6 l = this.j.l(s97Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(kb7Var);
        this.i.put(mb7Var, arrayList);
        l.b(new d25((Object) l, (Object) new z63(this, mb7Var, ib7Var, s97Var), (byte) 0), new bj2(this, (byte) 3));
    }

    @Override // y97
    public final void k() {
        g0(1, new xa7(this, (byte) 12), ((ba7) this.p.b).c(), true);
    }

    public final void k0(final d67 d67Var, final boolean z, final boolean z2) {
        g0(31, new kb7() { // from class: va7
            @Override // kb7
            public final void a(s97 s97Var) {
                lb7 lb7Var = lb7.this;
                dta o = lb7Var.j.o(s97Var, x06.u(d67Var), -1, -9223372036854775807L);
                ba4 ba4Var = new ba4(lb7Var, s97Var, z, z2);
                o.b(new d25(o, ba4Var, (byte) 0), new bj2(lb7Var, (byte) 3));
            }
        }, ((ba7) this.p.b).c(), false);
    }

    public final boolean l0() {
        ta7 ta7Var = this.j;
        ta7Var.t();
        return this.A.a(17) && ta7Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        swc.c0(this.j.l, runnable);
    }

    @Override // y97
    public final void n() {
        g0(1, new xa7(this, (byte) 6), ((ba7) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        ta7 ta7Var = this.j;
        la7 la7Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((ba7) la7Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", ta7Var.b);
                intent.setComponent(componentName);
                ((ba7) la7Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(ta7Var.f, 0, intent, B));
            }
        }
        vl vlVar = this.q;
        if (vlVar != null) {
            ta7Var.f.unregisterReceiver(vlVar);
        }
        wl wlVar = this.o;
        if (wlVar != null && !wlVar.f.getAndSet(true)) {
            wlVar.c.execute(new ul(wlVar, (byte) 0));
        }
        ba7 ba7Var = (ba7) la7Var.b;
        MediaSession mediaSession = ba7Var.a;
        ba7Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                b2e.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        ba7Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        wl wlVar;
        int i;
        x06 x06Var = this.y;
        era eraVar = this.z;
        aw8 aw8Var = this.A;
        String str = sr2.h;
        v06 v06Var = new v06(4);
        for (int i2 = 0; i2 < x06Var.size(); i2++) {
            sr2 sr2Var = (sr2) x06Var.get(i2);
            dra draVar = sr2Var.a;
            if ((draVar == null || !eraVar.a.contains(draVar)) && ((i = sr2Var.b) == -1 || !aw8Var.a(i))) {
                if (sr2Var.f) {
                    sr2Var = new sr2(sr2Var.a, sr2Var.b, sr2Var.c, new Bundle(sr2Var.d), false, sr2Var.e, sr2Var.g);
                }
                v06Var.c(sr2Var);
            } else {
                v06Var.c(sr2Var);
            }
        }
        this.x = sr2.f(v06Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((wlVar = this.o) != null && wlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !sr2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !sr2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || sr2.b(2, this.x)) ? false : true);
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
        ((ba7) this.p.b).a.setExtras(bundle);
    }

    @Override // y97
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(pw8 pw8Var) {
        m0(new fb7(this, pw8Var, (byte) 1));
    }

    @Override // y97
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // y97
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // y97
    public final void w() {
        g0(2, new xa7(this, (byte) 7), ((ba7) this.p.b).c(), true);
    }

    @Override // y97
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
