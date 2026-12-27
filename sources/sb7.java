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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sb7 extends fa7 {
    public static final int B;
    public vw8 A;
    public final ta7 g;
    public final pu h;
    public final pu i;
    public final ab7 j;
    public final g4a k;
    public final s90 l;
    public final c1 m;
    public final boolean n;
    public final ul o;
    public final sa7 p;
    public final tl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public s90 u;
    public byte v;
    public final Bundle w;
    public t06 x;
    public t06 y;
    public wra z;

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
    public sb7(ab7 ab7Var, Uri uri, Handler handler, Bundle bundle, tq9 tq9Var, tq9 tq9Var2, wra wraVar, vw8 vw8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        sa7 sa7Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = ab7Var;
        boolean z2 = true;
        this.s = true;
        this.x = tq9Var;
        this.y = tq9Var2;
        this.z = wraVar;
        this.A = vw8Var;
        this.w = new Bundle(bundle2);
        this.h = new pu(0);
        this.i = new pu(0);
        Context context = ab7Var.f;
        this.k = g4a.M(context);
        this.l = new s90(this);
        ta7 ta7Var = new ta7(ab7Var);
        this.g = ta7Var;
        this.t = 300000;
        this.m = new c1(ab7Var.l.getLooper(), ta7Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = ghe.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!tq9Var2.isEmpty()) {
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
                            rmf.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        String str4 = ghe.a;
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", ab7Var.i});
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
                    sa7Var = new sa7(context, str, componentName2, pendingIntent, bundle3);
                    this.p = sa7Var;
                    if (i >= 31 && componentName != null) {
                        k00.C(sa7Var, componentName);
                    }
                    sa7Var.G(this, handler);
                    this.o = z ? new ul(context, new bb7(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!tq9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", ab7Var.i});
        if (i >= 31) {
        }
        sa7Var = new sa7(context, str, componentName2, pendingIntent, bundle3);
        this.p = sa7Var;
        if (i >= 31) {
            k00.C(sa7Var, componentName);
        }
        sa7Var.G(this, handler);
        this.o = z ? new ul(context, new bb7(this, (byte) 0)) : null;
    }

    public static l67 e0(String str, Uri uri, String str2, Bundle bundle) {
        y57 y57Var = new y57();
        if (str == null) {
            str = "";
        }
        y57Var.b = str;
        t63 t63Var = new t63((byte) 22, false);
        t63Var.b = uri;
        t63Var.c = str2;
        t63Var.d = bundle;
        y57Var.m = new h67(t63Var);
        return y57Var.a();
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

    @Override // fa7
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // fa7
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // fa7
    public final void E(t57 t57Var) {
        if (t57Var == null) {
            return;
        }
        g0(20, new jb7(this, t57Var, (byte) 1), ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void F() {
        g0(11, new eb7(this, (byte) 4), ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void G(long j) {
        g0(5, new db7(this, j, (byte) 1), ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new rb7() { // from class: nb7
            @Override // rb7
            public final void a(z97 z97Var) {
                ab7 ab7Var = sb7.this.j;
                ab7Var.t();
                ab7Var.t.e(f);
            }
        }, ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void K(kk9 kk9Var) {
        L(kk9Var);
    }

    @Override // fa7
    public final void L(kk9 kk9Var) {
        ik9 c = kf6.c(kk9Var);
        if (c != null) {
            h0(null, 40010, new eb7(this, c), ((ia7) this.p.b).c());
            return;
        }
        rmf.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + kk9Var);
    }

    @Override // fa7
    public final void M(int i) {
        g0(15, new gb7(this, i, (byte) 0), ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void P(int i) {
        g0(14, new gb7(this, i, (byte) 1), ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void S() {
        ab7 ab7Var = this.j;
        ab7Var.t();
        boolean m0 = ab7Var.t.m0(9);
        sa7 sa7Var = this.p;
        if (m0) {
            g0(9, new eb7(this, (byte) 10), ((ia7) sa7Var.b).c(), true);
        } else {
            g0(8, new eb7(this, (byte) 11), ((ia7) sa7Var.b).c(), true);
        }
    }

    @Override // fa7
    public final void V() {
        ab7 ab7Var = this.j;
        ab7Var.t();
        boolean m0 = ab7Var.t.m0(7);
        sa7 sa7Var = this.p;
        if (m0) {
            g0(7, new eb7(this, (byte) 2), ((ia7) sa7Var.b).c(), true);
        } else {
            g0(6, new eb7(this, (byte) 3), ((ia7) sa7Var.b).c(), true);
        }
    }

    @Override // fa7
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new db7(this, j, (byte) 0), ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void b0() {
        g0(3, new eb7(this, (byte) 8), ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void c(t57 t57Var) {
        if (t57Var != null) {
            g0(20, new fb7(this, t57Var, -1), ((ia7) this.p.b).c(), false);
        }
    }

    @Override // fa7
    public final void d(t57 t57Var, int i) {
        if (t57Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new fb7(this, t57Var, i), ((ia7) this.p.b).c(), false);
            }
        }
    }

    @Override // fa7
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final vra vraVar = new vra(str, Bundle.EMPTY);
            h0(vraVar, 0, new rb7(vraVar, bundle, resultReceiver) { // from class: hb7
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // rb7
                public final void a(z97 z97Var) {
                    ab7 ab7Var = sb7.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    i06 m = ab7Var.m(z97Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new dt6(m, resultReceiver2, (byte) 28), cv3.a);
                    }
                }
            }, ((ia7) this.p.b).c());
            return;
        }
        ysa ysaVar = this.j.j;
        ysaVar.getClass();
        Bundle bundle2 = new Bundle();
        zsa zsaVar = ysaVar.a;
        bundle2.putInt(ysa.b, 0);
        String str2 = ysa.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(zsa.f, zsaVar.a);
        bundle3.putInt(zsa.g, 0);
        bundle3.putInt(zsa.h, 1011001300);
        bundle3.putString(zsa.i, zsaVar.b);
        bundle3.putString(zsa.j, "");
        bundle3.putBinder(zsa.l, zsaVar.c);
        bundle3.putParcelable(zsa.k, null);
        bundle3.putBundle(zsa.m, zsaVar.d);
        bundle3.putInt(zsa.n, 10);
        MediaSession.Token token = zsaVar.e;
        if (token != null) {
            bundle3.putParcelable(zsa.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nw8 f0(kx8 kx8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        cd4 U = kx8Var.U();
        boolean z = kx8Var.m0(16) && !kx8Var.P0();
        boolean z2 = U != null || ghe.i0(kx8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = kf6.a;
            if (kx8Var.U() != null) {
                i = 7;
            } else {
                int h = kx8Var.h();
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
                        po6.j(ayb.i(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        vw8 a = l1h.a(this.A, kx8Var.q());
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
        nw8 nw8Var = obj;
        if (!this.y.isEmpty() && mr2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && mr2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (kx8Var.m0(17)) {
            int l0 = kx8Var.l0();
            int i8 = kf6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = kx8Var.k().a;
        float f2 = (kx8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        l67 S0 = kx8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long j7 = kx8Var.j();
            j6 = kx8Var.b0();
            j2 = j7;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            mr2 mr2Var = (mr2) this.x.get(i9);
            vra vraVar = mr2Var.a;
            Bundle bundle2 = mr2Var.d;
            if (vraVar != null) {
                Bundle bundle3 = vraVar.c;
                String str3 = vraVar.b;
                if (mr2Var.f && vraVar.a == 0) {
                    wra wraVar = this.z;
                    if ((vraVar != null && wraVar.a.contains(vraVar)) || (((i5 = mr2Var.b) != -1 && a.a(i5)) || mr2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            po6.j("You must specify an action to build a CustomAction");
                            return nw8Var;
                        }
                        po6.j("You must specify a name to build a CustomAction");
                        return nw8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = kf6.a;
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
            str = nw8Var;
            i3 = 0;
        }
        return new nw8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // fa7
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
        vra vraVar = new vra(str, bundle);
        boolean i = mr2.i(str);
        sa7 sa7Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(vraVar, 0, new eb7(this, vraVar, bundle), ((ia7) sa7Var.b).c());
            return;
        }
        try {
            mr2 c = mr2.c(vraVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                rmf.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            vra vraVar2 = c.a;
            if (vraVar2 != null) {
                i4h.q(vraVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new eb7(this, (ik9) obj), ((ia7) sa7Var.b).c());
                return;
            }
            ab7 ab7Var = this.j;
            ab7Var.t();
            kx8 kx8Var = ab7Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!kx8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new eb7(this, (byte) 6), ((ia7) sa7Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new jb7(this, c, objArr == true ? 1 : 0), ((ia7) sa7Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((l67) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            rmf.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(vraVar.b), e);
        }
    }

    public final void g0(int i, rb7 rb7Var, tb7 tb7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (tb7Var != null) {
            m0(new mq3(this, tb7Var, i, rb7Var, z));
            return;
        }
        rmf.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // fa7
    public final void h() {
        g0(12, new eb7(this, (byte) 5), ((ia7) this.p.b).c(), true);
    }

    public final void h0(final vra vraVar, final int i, final rb7 rb7Var, final tb7 tb7Var) {
        if (tb7Var != null) {
            m0(new Runnable() { // from class: ib7
                @Override // java.lang.Runnable
                public final void run() {
                    final sb7 sb7Var = sb7.this;
                    final vra vraVar2 = vraVar;
                    final char c = i;
                    final rb7 rb7Var2 = rb7Var;
                    sb7Var.j0(tb7Var, new rb7() { // from class: lb7
                        @Override // rb7
                        public final void a(z97 z97Var) {
                            rb7 rb7Var3 = rb7Var2;
                            ta7 ta7Var = sb7.this.g;
                            vra vraVar3 = vraVar2;
                            if (vraVar3 != null) {
                                if (!ta7Var.e0(z97Var, vraVar3)) {
                                    return;
                                }
                            } else if (!ta7Var.d0(z97Var, c)) {
                                return;
                            }
                            try {
                                rb7Var3.a(z97Var);
                            } catch (RemoteException e) {
                                rmf.h("MediaSessionLegacyStub", "Exception in " + z97Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = vraVar;
        if (vraVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        rmf.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // fa7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        tb7 c = ((ia7) this.p.b).c();
        c.getClass();
        z97 z97Var = new z97(c, 0, 0, false, null, Bundle.EMPTY);
        ab7 ab7Var = this.j;
        sb7 sb7Var = ab7Var.h;
        Context context = ab7Var.f;
        xa7 xa7Var = ab7Var.d;
        KeyEvent a = ypg.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            ab7Var.t();
            ab7Var.e.getClass();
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
            rt6 rt6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                rt6 rt6Var2 = xa7Var.a;
                if (rt6Var2 != null) {
                    xa7Var.removeCallbacks(rt6Var2);
                    rt6 rt6Var3 = xa7Var.a;
                    xa7Var.a = null;
                    rt6Var = rt6Var3;
                }
                if (rt6Var != null) {
                    ghe.c0(xa7Var, rt6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                rt6 rt6Var4 = xa7Var.a;
                if (rt6Var4 != null) {
                    xa7Var.removeCallbacks(rt6Var4);
                    rt6 rt6Var5 = xa7Var.a;
                    xa7Var.a = null;
                    rt6Var = rt6Var5;
                }
                if (rt6Var != null) {
                    ghe.c0(xa7Var, rt6Var);
                }
            } else {
                rt6 rt6Var6 = xa7Var.a;
                if (rt6Var6 == null) {
                    rt6 rt6Var7 = new rt6((Object) xa7Var, (Object) z97Var, (Object) a, (byte) 16);
                    xa7Var.a = rt6Var7;
                    xa7Var.postDelayed(rt6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (rt6Var6 != null) {
                    xa7Var.removeCallbacks(rt6Var6);
                    xa7Var.a = null;
                }
                z = true;
                if (!ab7Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || ab7Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    sb7Var.S();
                    return true;
                }
            }
            z = false;
            if (!ab7Var.x) {
            }
        }
        return false;
    }

    public final void j0(tb7 tb7Var, rb7 rb7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((ia7) this.p.b).a.isActive()) {
            rmf.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + tb7Var.a.b);
            return;
        }
        z97 L = this.g.L(tb7Var);
        if (L != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, L);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, L), j);
            try {
                rb7Var.a(L);
                return;
            } catch (RemoteException e) {
                rmf.h("MediaSessionLegacyStub", "Exception in " + L, e);
                return;
            }
        }
        if (this.h.containsKey(tb7Var)) {
            List list = (List) this.i.get(tb7Var);
            list.getClass();
            list.add(rb7Var);
            return;
        }
        pb7 pb7Var = new pb7(tb7Var);
        z97 z97Var = new z97(tb7Var, 0, 0, this.k.Q(tb7Var), pb7Var, Bundle.EMPTY);
        xk6 l = this.j.l(z97Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(rb7Var);
        this.i.put(tb7Var, arrayList);
        l.b(new z15((Object) l, (Object) new t63(this, tb7Var, pb7Var, z97Var), (byte) 0), new ui2(this, (byte) 3));
    }

    @Override // fa7
    public final void k() {
        g0(1, new eb7(this, (byte) 12), ((ia7) this.p.b).c(), true);
    }

    public final void k0(final l67 l67Var, final boolean z, final boolean z2) {
        g0(31, new rb7() { // from class: cb7
            @Override // rb7
            public final void a(z97 z97Var) {
                sb7 sb7Var = sb7.this;
                wta o = sb7Var.j.o(z97Var, t06.u(l67Var), -1, -9223372036854775807L);
                x94 x94Var = new x94(sb7Var, z97Var, z, z2);
                o.b(new z15(o, x94Var, (byte) 0), new ui2(sb7Var, (byte) 3));
            }
        }, ((ia7) this.p.b).c(), false);
    }

    public final boolean l0() {
        ab7 ab7Var = this.j;
        ab7Var.t();
        return this.A.a(17) && ab7Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        ghe.c0(this.j.l, runnable);
    }

    @Override // fa7
    public final void n() {
        g0(1, new eb7(this, (byte) 6), ((ia7) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        ab7 ab7Var = this.j;
        sa7 sa7Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((ia7) sa7Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", ab7Var.b);
                intent.setComponent(componentName);
                ((ia7) sa7Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(ab7Var.f, 0, intent, B));
            }
        }
        tl tlVar = this.q;
        if (tlVar != null) {
            ab7Var.f.unregisterReceiver(tlVar);
        }
        ul ulVar = this.o;
        if (ulVar != null && !ulVar.f.getAndSet(true)) {
            ulVar.c.execute(new sl(ulVar, (byte) 0));
        }
        ia7 ia7Var = (ia7) sa7Var.b;
        MediaSession mediaSession = ia7Var.a;
        ia7Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                rmf.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        ia7Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ul ulVar;
        int i;
        t06 t06Var = this.y;
        wra wraVar = this.z;
        vw8 vw8Var = this.A;
        String str = mr2.h;
        r06 r06Var = new r06(4);
        for (int i2 = 0; i2 < t06Var.size(); i2++) {
            mr2 mr2Var = (mr2) t06Var.get(i2);
            vra vraVar = mr2Var.a;
            if ((vraVar == null || !wraVar.a.contains(vraVar)) && ((i = mr2Var.b) == -1 || !vw8Var.a(i))) {
                if (mr2Var.f) {
                    mr2Var = new mr2(mr2Var.a, mr2Var.b, mr2Var.c, new Bundle(mr2Var.d), false, mr2Var.e, mr2Var.g);
                }
                r06Var.c(mr2Var);
            } else {
                r06Var.c(mr2Var);
            }
        }
        this.x = mr2.f(r06Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((ulVar = this.o) != null && ulVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !mr2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !mr2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || mr2.b(2, this.x)) ? false : true);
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
        ((ia7) this.p.b).a.setExtras(bundle);
    }

    @Override // fa7
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(kx8 kx8Var) {
        m0(new mb7(this, kx8Var, (byte) 1));
    }

    @Override // fa7
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // fa7
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // fa7
    public final void w() {
        g0(2, new eb7(this, (byte) 7), ((ia7) this.p.b).c(), true);
    }

    @Override // fa7
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
