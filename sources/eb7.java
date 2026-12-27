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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class eb7 extends r97 {
    public static final int B;
    public vv8 A;
    public final fa7 g;
    public final pu h;
    public final pu i;
    public final ma7 j;
    public final h3a k;
    public final s90 l;
    public final c1 m;
    public final boolean n;
    public final ul o;
    public final ea7 p;
    public final tl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public s90 u;
    public byte v;
    public final Bundle w;
    public r06 x;
    public r06 y;
    public xqa z;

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
    public eb7(ma7 ma7Var, Uri uri, Handler handler, Bundle bundle, up9 up9Var, up9 up9Var2, xqa xqaVar, vv8 vv8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        ea7 ea7Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = ma7Var;
        boolean z2 = true;
        this.s = true;
        this.x = up9Var;
        this.y = up9Var2;
        this.z = xqaVar;
        this.A = vv8Var;
        this.w = new Bundle(bundle2);
        this.h = new pu(0);
        this.i = new pu(0);
        Context context = ma7Var.f;
        this.k = h3a.M(context);
        this.l = new s90(this);
        fa7 fa7Var = new fa7(ma7Var);
        this.g = fa7Var;
        this.t = 300000;
        this.m = new c1(ma7Var.l.getLooper(), fa7Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = ufe.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!up9Var2.isEmpty()) {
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
                            flf.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        tl tlVar = new tl(this, (byte) 9);
                        this.q = tlVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str4 = ufe.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(tlVar, intentFilter);
                        } else {
                            context.registerReceiver(tlVar, intentFilter, 4);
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", ma7Var.i});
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
                    ea7Var = new ea7(context, str, componentName2, pendingIntent, bundle3);
                    this.p = ea7Var;
                    if (i >= 31 && componentName != null) {
                        k00.C(ea7Var, componentName);
                    }
                    ea7Var.G(this, handler);
                    this.o = z ? new ul(context, new na7(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!up9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", ma7Var.i});
        if (i >= 31) {
        }
        ea7Var = new ea7(context, str, componentName2, pendingIntent, bundle3);
        this.p = ea7Var;
        if (i >= 31) {
            k00.C(ea7Var, componentName);
        }
        ea7Var.G(this, handler);
        this.o = z ? new ul(context, new na7(this, (byte) 0)) : null;
    }

    public static x57 e0(String str, Uri uri, String str2, Bundle bundle) {
        k57 k57Var = new k57();
        if (str == null) {
            str = "";
        }
        k57Var.b = str;
        s63 s63Var = new s63((byte) 22, false);
        s63Var.b = uri;
        s63Var.c = str2;
        s63Var.d = bundle;
        k57Var.m = new t57(s63Var);
        return k57Var.a();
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

    @Override // r97
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // r97
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // r97
    public final void E(f57 f57Var) {
        if (f57Var == null) {
            return;
        }
        g0(20, new va7(this, f57Var, (byte) 1), ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void F() {
        g0(11, new qa7(this, (byte) 4), ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void G(long j) {
        g0(5, new pa7(this, j, (byte) 1), ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new db7() { // from class: za7
            @Override // db7
            public final void a(l97 l97Var) {
                ma7 ma7Var = eb7.this.j;
                ma7Var.t();
                ma7Var.t.e(f);
            }
        }, ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void K(kj9 kj9Var) {
        L(kj9Var);
    }

    @Override // r97
    public final void L(kj9 kj9Var) {
        ij9 c = if6.c(kj9Var);
        if (c != null) {
            h0(null, 40010, new qa7(this, c), ((u97) this.p.b).c());
            return;
        }
        flf.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + kj9Var);
    }

    @Override // r97
    public final void M(int i) {
        g0(15, new sa7(this, i, (byte) 0), ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void P(int i) {
        g0(14, new sa7(this, i, (byte) 1), ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void S() {
        ma7 ma7Var = this.j;
        ma7Var.t();
        boolean m0 = ma7Var.t.m0(9);
        ea7 ea7Var = this.p;
        if (m0) {
            g0(9, new qa7(this, (byte) 10), ((u97) ea7Var.b).c(), true);
        } else {
            g0(8, new qa7(this, (byte) 11), ((u97) ea7Var.b).c(), true);
        }
    }

    @Override // r97
    public final void V() {
        ma7 ma7Var = this.j;
        ma7Var.t();
        boolean m0 = ma7Var.t.m0(7);
        ea7 ea7Var = this.p;
        if (m0) {
            g0(7, new qa7(this, (byte) 2), ((u97) ea7Var.b).c(), true);
        } else {
            g0(6, new qa7(this, (byte) 3), ((u97) ea7Var.b).c(), true);
        }
    }

    @Override // r97
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new pa7(this, j, (byte) 0), ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void b0() {
        g0(3, new qa7(this, (byte) 8), ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void c(f57 f57Var) {
        if (f57Var != null) {
            g0(20, new ra7(this, f57Var, -1), ((u97) this.p.b).c(), false);
        }
    }

    @Override // r97
    public final void d(f57 f57Var, int i) {
        if (f57Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new ra7(this, f57Var, i), ((u97) this.p.b).c(), false);
            }
        }
    }

    @Override // r97
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final wqa wqaVar = new wqa(str, Bundle.EMPTY);
            h0(wqaVar, 0, new db7(wqaVar, bundle, resultReceiver) { // from class: ta7
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // db7
                public final void a(l97 l97Var) {
                    ma7 ma7Var = eb7.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    g06 m = ma7Var.m(l97Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new bt6(m, resultReceiver2, (byte) 27), bv3.a);
                    }
                }
            }, ((u97) this.p.b).c());
            return;
        }
        zra zraVar = this.j.j;
        zraVar.getClass();
        Bundle bundle2 = new Bundle();
        asa asaVar = zraVar.a;
        bundle2.putInt(zra.b, 0);
        String str2 = zra.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(asa.f, asaVar.a);
        bundle3.putInt(asa.g, 0);
        bundle3.putInt(asa.h, 1011001300);
        bundle3.putString(asa.i, asaVar.b);
        bundle3.putString(asa.j, "");
        bundle3.putBinder(asa.l, asaVar.c);
        bundle3.putParcelable(asa.k, null);
        bundle3.putBundle(asa.m, asaVar.d);
        bundle3.putInt(asa.n, 10);
        MediaSession.Token token = asaVar.e;
        if (token != null) {
            bundle3.putParcelable(asa.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nv8 f0(kw8 kw8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        bd4 U = kw8Var.U();
        boolean z = kw8Var.m0(16) && !kw8Var.P0();
        boolean z2 = U != null || ufe.i0(kw8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = if6.a;
            if (kw8Var.U() != null) {
                i = 7;
            } else {
                int h = kw8Var.h();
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
                        no6.j(uwb.i(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        vv8 a = xzg.a(this.A, kw8Var.q());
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
        nv8 nv8Var = obj;
        if (!this.y.isEmpty() && lr2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && lr2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (kw8Var.m0(17)) {
            int l0 = kw8Var.l0();
            int i8 = if6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = kw8Var.k().a;
        float f2 = (kw8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        x57 S0 = kw8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long j7 = kw8Var.j();
            j6 = kw8Var.b0();
            j2 = j7;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            lr2 lr2Var = (lr2) this.x.get(i9);
            wqa wqaVar = lr2Var.a;
            Bundle bundle2 = lr2Var.d;
            if (wqaVar != null) {
                Bundle bundle3 = wqaVar.c;
                String str3 = wqaVar.b;
                if (lr2Var.f && wqaVar.a == 0) {
                    xqa xqaVar = this.z;
                    if ((wqaVar != null && xqaVar.a.contains(wqaVar)) || (((i5 = lr2Var.b) != -1 && a.a(i5)) || lr2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            no6.j("You must specify an action to build a CustomAction");
                            return nv8Var;
                        }
                        no6.j("You must specify a name to build a CustomAction");
                        return nv8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = if6.a;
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
            str = nv8Var;
            i3 = 0;
        }
        return new nv8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // r97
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
        wqa wqaVar = new wqa(str, bundle);
        boolean i = lr2.i(str);
        ea7 ea7Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(wqaVar, 0, new qa7(this, wqaVar, bundle), ((u97) ea7Var.b).c());
            return;
        }
        try {
            lr2 c = lr2.c(wqaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                flf.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            wqa wqaVar2 = c.a;
            if (wqaVar2 != null) {
                v2h.q(wqaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new qa7(this, (ij9) obj), ((u97) ea7Var.b).c());
                return;
            }
            ma7 ma7Var = this.j;
            ma7Var.t();
            kw8 kw8Var = ma7Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!kw8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new qa7(this, (byte) 6), ((u97) ea7Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new va7(this, c, objArr == true ? 1 : 0), ((u97) ea7Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((x57) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            flf.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(wqaVar.b), e);
        }
    }

    public final void g0(int i, db7 db7Var, fb7 fb7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (fb7Var != null) {
            m0(new lq3(this, fb7Var, i, db7Var, z));
            return;
        }
        flf.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // r97
    public final void h() {
        g0(12, new qa7(this, (byte) 5), ((u97) this.p.b).c(), true);
    }

    public final void h0(final wqa wqaVar, final int i, final db7 db7Var, final fb7 fb7Var) {
        if (fb7Var != null) {
            m0(new Runnable() { // from class: ua7
                @Override // java.lang.Runnable
                public final void run() {
                    final eb7 eb7Var = eb7.this;
                    final wqa wqaVar2 = wqaVar;
                    final char c = i;
                    final db7 db7Var2 = db7Var;
                    eb7Var.j0(fb7Var, new db7() { // from class: xa7
                        @Override // db7
                        public final void a(l97 l97Var) {
                            db7 db7Var3 = db7Var2;
                            fa7 fa7Var = eb7.this.g;
                            wqa wqaVar3 = wqaVar2;
                            if (wqaVar3 != null) {
                                if (!fa7Var.e0(l97Var, wqaVar3)) {
                                    return;
                                }
                            } else if (!fa7Var.d0(l97Var, c)) {
                                return;
                            }
                            try {
                                db7Var3.a(l97Var);
                            } catch (RemoteException e) {
                                flf.h("MediaSessionLegacyStub", "Exception in " + l97Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = wqaVar;
        if (wqaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        flf.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // r97
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        fb7 c = ((u97) this.p.b).c();
        c.getClass();
        l97 l97Var = new l97(c, 0, 0, false, null, Bundle.EMPTY);
        ma7 ma7Var = this.j;
        eb7 eb7Var = ma7Var.h;
        Context context = ma7Var.f;
        ja7 ja7Var = ma7Var.d;
        KeyEvent a = kog.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            ma7Var.t();
            ma7Var.e.getClass();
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
            pt6 pt6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                pt6 pt6Var2 = ja7Var.a;
                if (pt6Var2 != null) {
                    ja7Var.removeCallbacks(pt6Var2);
                    pt6 pt6Var3 = ja7Var.a;
                    ja7Var.a = null;
                    pt6Var = pt6Var3;
                }
                if (pt6Var != null) {
                    ufe.c0(ja7Var, pt6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                pt6 pt6Var4 = ja7Var.a;
                if (pt6Var4 != null) {
                    ja7Var.removeCallbacks(pt6Var4);
                    pt6 pt6Var5 = ja7Var.a;
                    ja7Var.a = null;
                    pt6Var = pt6Var5;
                }
                if (pt6Var != null) {
                    ufe.c0(ja7Var, pt6Var);
                }
            } else {
                pt6 pt6Var6 = ja7Var.a;
                if (pt6Var6 == null) {
                    pt6 pt6Var7 = new pt6((Object) ja7Var, (Object) l97Var, (Object) a, (byte) 16);
                    ja7Var.a = pt6Var7;
                    ja7Var.postDelayed(pt6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (pt6Var6 != null) {
                    ja7Var.removeCallbacks(pt6Var6);
                    ja7Var.a = null;
                }
                z = true;
                if (!ma7Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || ma7Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    eb7Var.S();
                    return true;
                }
            }
            z = false;
            if (!ma7Var.x) {
            }
        }
        return false;
    }

    public final void j0(fb7 fb7Var, db7 db7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((u97) this.p.b).a.isActive()) {
            flf.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + fb7Var.a.b);
            return;
        }
        l97 L = this.g.L(fb7Var);
        if (L != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, L);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, L), j);
            try {
                db7Var.a(L);
                return;
            } catch (RemoteException e) {
                flf.h("MediaSessionLegacyStub", "Exception in " + L, e);
                return;
            }
        }
        if (this.h.containsKey(fb7Var)) {
            List list = (List) this.i.get(fb7Var);
            list.getClass();
            list.add(db7Var);
            return;
        }
        bb7 bb7Var = new bb7(fb7Var);
        l97 l97Var = new l97(fb7Var, 0, 0, this.k.Q(fb7Var), bb7Var, Bundle.EMPTY);
        vk6 l = this.j.l(l97Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(db7Var);
        this.i.put(fb7Var, arrayList);
        l.b(new y15((Object) l, (Object) new s63(this, fb7Var, bb7Var, l97Var), (byte) 0), new ti2(this, (byte) 3));
    }

    @Override // r97
    public final void k() {
        g0(1, new qa7(this, (byte) 12), ((u97) this.p.b).c(), true);
    }

    public final void k0(final x57 x57Var, final boolean z, final boolean z2) {
        g0(31, new db7() { // from class: oa7
            @Override // db7
            public final void a(l97 l97Var) {
                eb7 eb7Var = eb7.this;
                wsa o = eb7Var.j.o(l97Var, r06.u(x57Var), -1, -9223372036854775807L);
                w94 w94Var = new w94(eb7Var, l97Var, z, z2);
                o.b(new y15(o, w94Var, (byte) 0), new ti2(eb7Var, (byte) 3));
            }
        }, ((u97) this.p.b).c(), false);
    }

    public final boolean l0() {
        ma7 ma7Var = this.j;
        ma7Var.t();
        return this.A.a(17) && ma7Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        ufe.c0(this.j.l, runnable);
    }

    @Override // r97
    public final void n() {
        g0(1, new qa7(this, (byte) 6), ((u97) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        ma7 ma7Var = this.j;
        ea7 ea7Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((u97) ea7Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", ma7Var.b);
                intent.setComponent(componentName);
                ((u97) ea7Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(ma7Var.f, 0, intent, B));
            }
        }
        tl tlVar = this.q;
        if (tlVar != null) {
            ma7Var.f.unregisterReceiver(tlVar);
        }
        ul ulVar = this.o;
        if (ulVar != null && !ulVar.f.getAndSet(true)) {
            ulVar.c.execute(new sl(ulVar, (byte) 0));
        }
        u97 u97Var = (u97) ea7Var.b;
        MediaSession mediaSession = u97Var.a;
        u97Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                flf.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        u97Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ul ulVar;
        int i;
        r06 r06Var = this.y;
        xqa xqaVar = this.z;
        vv8 vv8Var = this.A;
        String str = lr2.h;
        p06 p06Var = new p06(4);
        for (int i2 = 0; i2 < r06Var.size(); i2++) {
            lr2 lr2Var = (lr2) r06Var.get(i2);
            wqa wqaVar = lr2Var.a;
            if ((wqaVar == null || !xqaVar.a.contains(wqaVar)) && ((i = lr2Var.b) == -1 || !vv8Var.a(i))) {
                if (lr2Var.f) {
                    lr2Var = new lr2(lr2Var.a, lr2Var.b, lr2Var.c, new Bundle(lr2Var.d), false, lr2Var.e, lr2Var.g);
                }
                p06Var.c(lr2Var);
            } else {
                p06Var.c(lr2Var);
            }
        }
        this.x = lr2.f(p06Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((ulVar = this.o) != null && ulVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !lr2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !lr2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || lr2.b(2, this.x)) ? false : true);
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
        ((u97) this.p.b).a.setExtras(bundle);
    }

    @Override // r97
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(kw8 kw8Var) {
        m0(new ya7(this, kw8Var, (byte) 1));
    }

    @Override // r97
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // r97
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // r97
    public final void w() {
        g0(2, new qa7(this, (byte) 7), ((u97) this.p.b).c(), true);
    }

    @Override // r97
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
