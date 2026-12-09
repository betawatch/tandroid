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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class i47 extends v27 {
    public static final int B;
    public ao8 A;
    public final j37 g;
    public final ot h;
    public final ot i;
    public final q37 j;
    public final xu9 k;
    public final i80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final i37 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public i80 u;
    public byte v;
    public final Bundle w;
    public cu5 x;
    public cu5 y;
    public iha z;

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
    public i47(q37 q37Var, Uri uri, Handler handler, Bundle bundle, mh9 mh9Var, mh9 mh9Var2, iha ihaVar, ao8 ao8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        i37 i37Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = q37Var;
        boolean z2 = true;
        this.s = true;
        this.x = mh9Var;
        this.y = mh9Var2;
        this.z = ihaVar;
        this.A = ao8Var;
        this.w = new Bundle(bundle2);
        this.h = new ot(0);
        this.i = new ot(0);
        Context context = q37Var.f;
        this.k = xu9.J(context);
        this.l = new i80(this);
        j37 j37Var = new j37(q37Var);
        this.g = j37Var;
        this.t = 300000;
        this.m = new d1(q37Var.l.getLooper(), j37Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = wkc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!mh9Var2.isEmpty()) {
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
                            ood.f("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        String str4 = wkc.a;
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", q37Var.i});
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
                    i37Var = new i37(context, str, componentName2, pendingIntent, bundle3);
                    this.p = i37Var;
                    if (i >= 31 && componentName != null) {
                        gz.B(i37Var, componentName);
                    }
                    i37Var.P(this, handler);
                    this.o = z ? new vk(context, new r37(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!mh9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", q37Var.i});
        if (i >= 31) {
        }
        i37Var = new i37(context, str, componentName2, pendingIntent, bundle3);
        this.p = i37Var;
        if (i >= 31) {
            gz.B(i37Var, componentName);
        }
        i37Var.P(this, handler);
        this.o = z ? new vk(context, new r37(this, (byte) 0)) : null;
    }

    public static yy6 e0(String str, Uri uri, String str2, Bundle bundle) {
        ly6 ly6Var = new ly6();
        if (str == null) {
            str = "";
        }
        ly6Var.a = str;
        xo3 xo3Var = new xo3((byte) 17, false);
        xo3Var.b = uri;
        xo3Var.c = str2;
        xo3Var.d = bundle;
        ly6Var.i = new uy6(xo3Var);
        return ly6Var.a();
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

    @Override // v27
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // v27
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // v27
    public final void E(gy6 gy6Var) {
        if (gy6Var == null) {
            return;
        }
        g0(20, new z37(this, gy6Var, (byte) 1), ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void F() {
        g0(11, new u37(this, (byte) 4), ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void G(long j) {
        g0(5, new t37(this, j, (byte) 1), ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new h47() { // from class: d47
            @Override // h47
            public final void a(p27 p27Var) {
                q37 q37Var = i47.this.j;
                q37Var.t();
                q37Var.t.d(f);
            }
        }, ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void K(bb9 bb9Var) {
        L(bb9Var);
    }

    @Override // v27
    public final void L(bb9 bb9Var) {
        za9 c = g86.c(bb9Var);
        if (c != null) {
            h0(null, 40010, new u37(this, c), ((y27) this.p.b).c());
            return;
        }
        ood.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + bb9Var);
    }

    @Override // v27
    public final void M(int i) {
        g0(15, new w37(this, i, (byte) 0), ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void P(int i) {
        g0(14, new w37(this, i, (byte) 1), ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void S() {
        q37 q37Var = this.j;
        q37Var.t();
        boolean m0 = q37Var.t.m0(9);
        i37 i37Var = this.p;
        if (m0) {
            g0(9, new u37(this, (byte) 10), ((y27) i37Var.b).c(), true);
        } else {
            g0(8, new u37(this, (byte) 11), ((y27) i37Var.b).c(), true);
        }
    }

    @Override // v27
    public final void V() {
        q37 q37Var = this.j;
        q37Var.t();
        boolean m0 = q37Var.t.m0(7);
        i37 i37Var = this.p;
        if (m0) {
            g0(7, new u37(this, (byte) 2), ((y27) i37Var.b).c(), true);
        } else {
            g0(6, new u37(this, (byte) 3), ((y27) i37Var.b).c(), true);
        }
    }

    @Override // v27
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new t37(this, j, (byte) 0), ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void b0() {
        g0(3, new u37(this, (byte) 8), ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void c(gy6 gy6Var) {
        if (gy6Var != null) {
            g0(20, new v37(this, gy6Var, -1), ((y27) this.p.b).c(), false);
        }
    }

    @Override // v27
    public final void d(gy6 gy6Var, int i) {
        if (gy6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new v37(this, gy6Var, i), ((y27) this.p.b).c(), false);
            }
        }
    }

    @Override // v27
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final hha hhaVar = new hha(str, Bundle.EMPTY);
            h0(hhaVar, 0, new h47(hhaVar, bundle, resultReceiver) { // from class: x37
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // h47
                public final void a(p27 p27Var) {
                    q37 q37Var = i47.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    qt5 m = q37Var.m(p27Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new qn6(m, resultReceiver2, (byte) 18), wq3.a);
                    }
                }
            }, ((y27) this.p.b).c());
            return;
        }
        kia kiaVar = this.j.j;
        kiaVar.getClass();
        Bundle bundle2 = new Bundle();
        lia liaVar = kiaVar.a;
        bundle2.putInt(kia.b, 0);
        String str2 = kia.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(lia.f, liaVar.a);
        bundle3.putInt(lia.g, 0);
        bundle3.putInt(lia.h, 1011001300);
        bundle3.putString(lia.i, liaVar.b);
        bundle3.putString(lia.j, "");
        bundle3.putBinder(lia.l, liaVar.c);
        bundle3.putParcelable(lia.k, null);
        bundle3.putBundle(lia.m, liaVar.d);
        bundle3.putInt(lia.n, 10);
        MediaSession.Token token = liaVar.e;
        if (token != null) {
            bundle3.putParcelable(lia.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final tn8 f0(po8 po8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        n84 U = po8Var.U();
        boolean z = po8Var.m0(16) && !po8Var.P0();
        boolean z2 = U != null || wkc.d0(po8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = g86.a;
            if (po8Var.U() != null) {
                i = 7;
            } else {
                int h = po8Var.h();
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
                        jh6.j(op9.k(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        ao8 a = z2f.a(this.A, po8Var.q());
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
        tn8 tn8Var = obj;
        if (!this.y.isEmpty() && bp2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && bp2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (po8Var.m0(17)) {
            int l0 = po8Var.l0();
            int i8 = g86.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = po8Var.j().a;
        float f2 = (po8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        yy6 S0 = po8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = po8Var.k();
            j6 = po8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            bp2 bp2Var = (bp2) this.x.get(i9);
            hha hhaVar = bp2Var.a;
            Bundle bundle2 = bp2Var.d;
            if (hhaVar != null) {
                Bundle bundle3 = hhaVar.c;
                String str3 = hhaVar.b;
                if (bp2Var.f && hhaVar.a == 0) {
                    iha ihaVar = this.z;
                    if ((hhaVar != null && ihaVar.a.contains(hhaVar)) || (((i5 = bp2Var.b) != -1 && a.a(i5)) || bp2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            jh6.j("You must specify an action to build a CustomAction");
                            return tn8Var;
                        }
                        jh6.j("You must specify a name to build a CustomAction");
                        return tn8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = g86.a;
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
            str = tn8Var;
            i3 = 0;
        }
        return new tn8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // v27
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
        hha hhaVar = new hha(str, bundle);
        boolean i = bp2.i(str);
        i37 i37Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(hhaVar, 0, new u37(this, hhaVar, bundle), ((y27) i37Var.b).c());
            return;
        }
        try {
            bp2 c = bp2.c(hhaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                ood.f("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            hha hhaVar2 = c.a;
            if (hhaVar2 != null) {
                p5f.p(hhaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new u37(this, (za9) obj), ((y27) i37Var.b).c());
                return;
            }
            q37 q37Var = this.j;
            q37Var.t();
            po8 po8Var = q37Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!po8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new u37(this, (byte) 6), ((y27) i37Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new z37(this, c, objArr == true ? 1 : 0), ((y27) i37Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((yy6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            ood.g("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(hhaVar.b), e);
        }
    }

    public final void g0(int i, h47 h47Var, j47 j47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (j47Var != null) {
            m0(new nm3(this, j47Var, i, h47Var, z));
            return;
        }
        ood.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // v27
    public final void h() {
        g0(12, new u37(this, (byte) 5), ((y27) this.p.b).c(), true);
    }

    public final void h0(final hha hhaVar, final int i, final h47 h47Var, final j47 j47Var) {
        if (j47Var != null) {
            m0(new Runnable() { // from class: y37
                @Override // java.lang.Runnable
                public final void run() {
                    final i47 i47Var = i47.this;
                    final hha hhaVar2 = hhaVar;
                    final char c = i;
                    final h47 h47Var2 = h47Var;
                    i47Var.j0(j47Var, new h47() { // from class: b47
                        @Override // h47
                        public final void a(p27 p27Var) {
                            h47 h47Var3 = h47Var2;
                            j37 j37Var = i47.this.g;
                            hha hhaVar3 = hhaVar2;
                            if (hhaVar3 != null) {
                                if (!j37Var.f0(p27Var, hhaVar3)) {
                                    return;
                                }
                            } else if (!j37Var.e0(p27Var, c)) {
                                return;
                            }
                            try {
                                h47Var3.a(p27Var);
                            } catch (RemoteException e) {
                                ood.g("MediaSessionLegacyStub", "Exception in " + p27Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = hhaVar;
        if (hhaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        ood.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // v27
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        j47 c = ((y27) this.p.b).c();
        c.getClass();
        p27 p27Var = new p27(c, 0, 0, false, null, Bundle.EMPTY);
        q37 q37Var = this.j;
        i47 i47Var = q37Var.h;
        Context context = q37Var.f;
        n37 n37Var = q37Var.d;
        KeyEvent a = hre.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            q37Var.t();
            q37Var.e.getClass();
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
            fn6 fn6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                fn6 fn6Var2 = n37Var.a;
                if (fn6Var2 != null) {
                    n37Var.removeCallbacks(fn6Var2);
                    fn6 fn6Var3 = n37Var.a;
                    n37Var.a = null;
                    fn6Var = fn6Var3;
                }
                if (fn6Var != null) {
                    wkc.X(n37Var, fn6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                fn6 fn6Var4 = n37Var.a;
                if (fn6Var4 != null) {
                    n37Var.removeCallbacks(fn6Var4);
                    fn6 fn6Var5 = n37Var.a;
                    n37Var.a = null;
                    fn6Var = fn6Var5;
                }
                if (fn6Var != null) {
                    wkc.X(n37Var, fn6Var);
                }
            } else {
                fn6 fn6Var6 = n37Var.a;
                if (fn6Var6 == null) {
                    fn6 fn6Var7 = new fn6((Object) n37Var, (Object) p27Var, (Object) a, (byte) 10);
                    n37Var.a = fn6Var7;
                    n37Var.postDelayed(fn6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (fn6Var6 != null) {
                    n37Var.removeCallbacks(fn6Var6);
                    n37Var.a = null;
                }
                z = true;
                if (!q37Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || q37Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    i47Var.S();
                    return true;
                }
            }
            z = false;
            if (!q37Var.x) {
            }
        }
        return false;
    }

    public final void j0(j47 j47Var, h47 h47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((y27) this.p.b).a.isActive()) {
            ood.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + j47Var.a.b);
            return;
        }
        p27 Q = this.g.Q(j47Var);
        if (Q != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, Q);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, Q), j);
            try {
                h47Var.a(Q);
                return;
            } catch (RemoteException e) {
                ood.g("MediaSessionLegacyStub", "Exception in " + Q, e);
                return;
            }
        }
        if (this.h.containsKey(j47Var)) {
            List list = (List) this.i.get(j47Var);
            list.getClass();
            list.add(h47Var);
            return;
        }
        f47 f47Var = new f47(j47Var);
        p27 p27Var = new p27(j47Var, 0, 0, this.k.K(j47Var), f47Var, Bundle.EMPTY);
        qd6 l = this.j.l(p27Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(h47Var);
        this.i.put(j47Var, arrayList);
        l.b(new iw4((Object) l, (Object) new xo3(this, j47Var, f47Var, p27Var), (byte) 0), new og2(this, (byte) 4));
    }

    @Override // v27
    public final void k() {
        g0(1, new u37(this, (byte) 12), ((y27) this.p.b).c(), true);
    }

    public final void k0(final yy6 yy6Var, final boolean z, final boolean z2) {
        g0(31, new h47() { // from class: s37
            @Override // h47
            public final void a(p27 p27Var) {
                i47 i47Var = i47.this;
                gja o = i47Var.j.o(p27Var, cu5.u(yy6Var), -1, -9223372036854775807L);
                o54 o54Var = new o54();
                o54Var.d = i47Var;
                o54Var.c = p27Var;
                o54Var.a = z;
                o54Var.b = z2;
                o.b(new iw4(o, o54Var, (byte) 0), new og2(i47Var, (byte) 4));
            }
        }, ((y27) this.p.b).c(), false);
    }

    public final boolean l0() {
        q37 q37Var = this.j;
        q37Var.t();
        return this.A.a(17) && q37Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        wkc.X(this.j.l, runnable);
    }

    @Override // v27
    public final void n() {
        g0(1, new u37(this, (byte) 6), ((y27) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        q37 q37Var = this.j;
        i37 i37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((y27) i37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", q37Var.b);
                intent.setComponent(componentName);
                ((y27) i37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(q37Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            q37Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        y27 y27Var = (y27) i37Var.b;
        MediaSession mediaSession = y27Var.a;
        y27Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                ood.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        y27Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        cu5 cu5Var = this.y;
        iha ihaVar = this.z;
        ao8 ao8Var = this.A;
        String str = bp2.h;
        zt5 zt5Var = new zt5(4);
        for (int i2 = 0; i2 < cu5Var.size(); i2++) {
            bp2 bp2Var = (bp2) cu5Var.get(i2);
            hha hhaVar = bp2Var.a;
            if ((hhaVar == null || !ihaVar.a.contains(hhaVar)) && ((i = bp2Var.b) == -1 || !ao8Var.a(i))) {
                if (bp2Var.f) {
                    bp2Var = new bp2(bp2Var.a, bp2Var.b, bp2Var.c, new Bundle(bp2Var.d), false, bp2Var.e, bp2Var.g);
                }
                zt5Var.c(bp2Var);
            } else {
                zt5Var.c(bp2Var);
            }
        }
        this.x = bp2.f(zt5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((vkVar = this.o) != null && vkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !bp2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !bp2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || bp2.b(2, this.x)) ? false : true);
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
        ((y27) this.p.b).a.setExtras(bundle);
    }

    @Override // v27
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(po8 po8Var) {
        m0(new c47(this, po8Var, (byte) 1));
    }

    @Override // v27
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // v27
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // v27
    public final void w() {
        g0(2, new u37(this, (byte) 7), ((y27) this.p.b).c(), true);
    }

    @Override // v27
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
