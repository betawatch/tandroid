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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v47 extends i37 {
    public static final int B;
    public lo8 A;
    public final bl2 g;
    public final bu h;
    public final bu i;
    public final d47 j;
    public final yu9 k;
    public final c90 l;
    public final c1 m;
    public final boolean n;
    public final hl o;
    public final v37 p;
    public final gl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public c90 u;
    public byte v;
    public final Bundle w;
    public dv5 x;
    public dv5 y;
    public oha z;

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
    public v47(d47 d47Var, Uri uri, Handler handler, Bundle bundle, oh9 oh9Var, oh9 oh9Var2, oha ohaVar, lo8 lo8Var, Bundle bundle2) {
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
        this.j = d47Var;
        boolean z2 = true;
        this.s = true;
        this.x = oh9Var;
        this.y = oh9Var2;
        this.z = ohaVar;
        this.A = lo8Var;
        this.w = new Bundle(bundle2);
        this.h = new bu(0);
        this.i = new bu(0);
        Context context = d47Var.f;
        this.k = yu9.J0(context);
        this.l = new c90(this);
        bl2 bl2Var = new bl2(d47Var);
        this.g = bl2Var;
        this.t = 300000;
        this.m = new c1(d47Var.l.getLooper(), bl2Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = t7f.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!oh9Var2.isEmpty()) {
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
                            cdg.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        String str4 = t7f.a;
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", d47Var.i});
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
                        vz.C(v37Var, componentName);
                    }
                    v37Var.H(this, handler);
                    this.o = z ? new hl(context, new e47(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!oh9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", d47Var.i});
        if (i >= 31) {
        }
        v37Var = new v37(context, str, componentName2, pendingIntent, bundle3);
        this.p = v37Var;
        if (i >= 31) {
            vz.C(v37Var, componentName);
        }
        v37Var.H(this, handler);
        this.o = z ? new hl(context, new e47(this, (byte) 0)) : null;
    }

    public static nz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        az6 az6Var = new az6();
        if (str == null) {
            str = "";
        }
        az6Var.b = str;
        bl2 bl2Var = new bl2((byte) 26, false);
        bl2Var.b = uri;
        bl2Var.c = str2;
        bl2Var.d = bundle;
        az6Var.m = new jz6(bl2Var);
        return az6Var.a();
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
    public final void E(vy6 vy6Var) {
        if (vy6Var == null) {
            return;
        }
        g0(20, new m47(this, vy6Var, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void F() {
        g0(11, new h47(this, (byte) 4), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void G(long j) {
        g0(5, new g47(this, j, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new u47() { // from class: q47
            @Override // u47
            public final void a(c37 c37Var) {
                d47 d47Var = v47.this.j;
                d47Var.t();
                d47Var.t.e(f);
            }
        }, ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void K(jb9 jb9Var) {
        L(jb9Var);
    }

    @Override // i37
    public final void L(jb9 jb9Var) {
        hb9 c = i96.c(jb9Var);
        if (c != null) {
            h0(null, 40010, new h47(this, c), ((l37) this.p.b).c());
            return;
        }
        cdg.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + jb9Var);
    }

    @Override // i37
    public final void M(int i) {
        g0(15, new j47(this, i, (byte) 0), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void P(int i) {
        g0(14, new j47(this, i, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void S() {
        d47 d47Var = this.j;
        d47Var.t();
        boolean m0 = d47Var.t.m0(9);
        v37 v37Var = this.p;
        if (m0) {
            g0(9, new h47(this, (byte) 10), ((l37) v37Var.b).c(), true);
        } else {
            g0(8, new h47(this, (byte) 11), ((l37) v37Var.b).c(), true);
        }
    }

    @Override // i37
    public final void V() {
        d47 d47Var = this.j;
        d47Var.t();
        boolean m0 = d47Var.t.m0(7);
        v37 v37Var = this.p;
        if (m0) {
            g0(7, new h47(this, (byte) 2), ((l37) v37Var.b).c(), true);
        } else {
            g0(6, new h47(this, (byte) 3), ((l37) v37Var.b).c(), true);
        }
    }

    @Override // i37
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new g47(this, j, (byte) 0), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void b0() {
        g0(3, new h47(this, (byte) 8), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void c(vy6 vy6Var) {
        if (vy6Var != null) {
            g0(20, new i47(this, vy6Var, -1), ((l37) this.p.b).c(), false);
        }
    }

    @Override // i37
    public final void d(vy6 vy6Var, int i) {
        if (vy6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new i47(this, vy6Var, i), ((l37) this.p.b).c(), false);
            }
        }
    }

    @Override // i37
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final nha nhaVar = new nha(str, Bundle.EMPTY);
            h0(nhaVar, 0, new u47(nhaVar, bundle, resultReceiver) { // from class: k47
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // u47
                public final void a(c37 c37Var) {
                    d47 d47Var = v47.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    su5 m = d47Var.m(c37Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new vm6(m, resultReceiver2, (byte) 27), bs3.a);
                    }
                }
            }, ((l37) this.p.b).c());
            return;
        }
        qia qiaVar = this.j.j;
        qiaVar.getClass();
        Bundle bundle2 = new Bundle();
        ria riaVar = qiaVar.a;
        bundle2.putInt(qia.b, 0);
        String str2 = qia.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(ria.f, riaVar.a);
        bundle3.putInt(ria.g, 0);
        bundle3.putInt(ria.h, 1011001300);
        bundle3.putString(ria.i, riaVar.b);
        bundle3.putString(ria.j, "");
        bundle3.putBinder(ria.l, riaVar.c);
        bundle3.putParcelable(ria.k, null);
        bundle3.putBundle(ria.m, riaVar.d);
        bundle3.putInt(ria.n, 10);
        MediaSession.Token token = riaVar.e;
        if (token != null) {
            bundle3.putParcelable(ria.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final do8 f0(ap8 ap8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        n94 U = ap8Var.U();
        boolean z = ap8Var.m0(16) && !ap8Var.P0();
        boolean z2 = U != null || t7f.i0(ap8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = i96.a;
            if (ap8Var.U() != null) {
                i = 7;
            } else {
                int h = ap8Var.h();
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
                        ji6.l(emb.j(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        lo8 a = dsh.a(this.A, ap8Var.q());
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
        do8 do8Var = obj;
        if (!this.y.isEmpty() && xo2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && xo2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (ap8Var.m0(17)) {
            int l0 = ap8Var.l0();
            int i8 = i96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = ap8Var.j().a;
        float f2 = (ap8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        nz6 S0 = ap8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = ap8Var.k();
            j6 = ap8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            xo2 xo2Var = (xo2) this.x.get(i9);
            nha nhaVar = xo2Var.a;
            Bundle bundle2 = xo2Var.d;
            if (nhaVar != null) {
                Bundle bundle3 = nhaVar.c;
                String str3 = nhaVar.b;
                if (xo2Var.f && nhaVar.a == 0) {
                    oha ohaVar = this.z;
                    if ((nhaVar != null && ohaVar.a.contains(nhaVar)) || (((i5 = xo2Var.b) != -1 && a.a(i5)) || xo2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            ji6.l("You must specify an action to build a CustomAction");
                            return do8Var;
                        }
                        ji6.l("You must specify a name to build a CustomAction");
                        return do8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = i96.a;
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
            str = do8Var;
            i3 = 0;
        }
        return new do8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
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
        nha nhaVar = new nha(str, bundle);
        boolean i = xo2.i(str);
        v37 v37Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(nhaVar, 0, new h47(this, nhaVar, bundle), ((l37) v37Var.b).c());
            return;
        }
        try {
            xo2 c = xo2.c(nhaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                cdg.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            nha nhaVar2 = c.a;
            if (nhaVar2 != null) {
                evh.q(nhaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new h47(this, (hb9) obj), ((l37) v37Var.b).c());
                return;
            }
            d47 d47Var = this.j;
            d47Var.t();
            ap8 ap8Var = d47Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!ap8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new h47(this, (byte) 6), ((l37) v37Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new m47(this, c, objArr == true ? 1 : 0), ((l37) v37Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((nz6) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            cdg.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(nhaVar.b), e);
        }
    }

    public final void g0(int i, u47 u47Var, w47 w47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (w47Var != null) {
            m0(new mn3(this, w47Var, i, u47Var, z));
            return;
        }
        cdg.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // i37
    public final void h() {
        g0(12, new h47(this, (byte) 5), ((l37) this.p.b).c(), true);
    }

    public final void h0(final nha nhaVar, final int i, final u47 u47Var, final w47 w47Var) {
        if (w47Var != null) {
            m0(new Runnable() { // from class: l47
                @Override // java.lang.Runnable
                public final void run() {
                    final v47 v47Var = v47.this;
                    final nha nhaVar2 = nhaVar;
                    final char c = i;
                    final u47 u47Var2 = u47Var;
                    v47Var.j0(w47Var, new u47() { // from class: o47
                        @Override // u47
                        public final void a(c37 c37Var) {
                            u47 u47Var3 = u47Var2;
                            bl2 bl2Var = v47.this.g;
                            nha nhaVar3 = nhaVar2;
                            if (nhaVar3 != null) {
                                if (!bl2Var.E(c37Var, nhaVar3)) {
                                    return;
                                }
                            } else if (!bl2Var.D(c37Var, c)) {
                                return;
                            }
                            try {
                                u47Var3.a(c37Var);
                            } catch (RemoteException e) {
                                cdg.h("MediaSessionLegacyStub", "Exception in " + c37Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = nhaVar;
        if (nhaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        cdg.b("MediaSessionLegacyStub", sb.toString());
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
        c37 c37Var = new c37(c, 0, 0, false, null, Bundle.EMPTY);
        d47 d47Var = this.j;
        v47 v47Var = d47Var.h;
        Context context = d47Var.f;
        a47 a47Var = d47Var.d;
        KeyEvent a = sgh.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            d47Var.t();
            d47Var.e.getClass();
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
            in6 in6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                in6 in6Var2 = a47Var.a;
                if (in6Var2 != null) {
                    a47Var.removeCallbacks(in6Var2);
                    in6 in6Var3 = a47Var.a;
                    a47Var.a = null;
                    in6Var = in6Var3;
                }
                if (in6Var != null) {
                    t7f.c0(a47Var, in6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                in6 in6Var4 = a47Var.a;
                if (in6Var4 != null) {
                    a47Var.removeCallbacks(in6Var4);
                    in6 in6Var5 = a47Var.a;
                    a47Var.a = null;
                    in6Var = in6Var5;
                }
                if (in6Var != null) {
                    t7f.c0(a47Var, in6Var);
                }
            } else {
                in6 in6Var6 = a47Var.a;
                if (in6Var6 == null) {
                    in6 in6Var7 = new in6((Object) a47Var, (Object) c37Var, (Object) a, (byte) 16);
                    a47Var.a = in6Var7;
                    a47Var.postDelayed(in6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (in6Var6 != null) {
                    a47Var.removeCallbacks(in6Var6);
                    a47Var.a = null;
                }
                z = true;
                if (!d47Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || d47Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    v47Var.S();
                    return true;
                }
            }
            z = false;
            if (!d47Var.x) {
            }
        }
        return false;
    }

    public final void j0(w47 w47Var, u47 u47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((l37) this.p.b).a.isActive()) {
            cdg.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + w47Var.a.b);
            return;
        }
        c37 u = this.g.u(w47Var);
        if (u != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, u);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, u), j);
            try {
                u47Var.a(u);
                return;
            } catch (RemoteException e) {
                cdg.h("MediaSessionLegacyStub", "Exception in " + u, e);
                return;
            }
        }
        if (this.h.containsKey(w47Var)) {
            List list = (List) this.i.get(w47Var);
            list.getClass();
            list.add(u47Var);
            return;
        }
        s47 s47Var = new s47(w47Var);
        c37 c37Var = new c37(w47Var, 0, 0, this.k.L0(w47Var), s47Var, Bundle.EMPTY);
        se6 l = this.j.l(c37Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(u47Var);
        this.i.put(w47Var, arrayList);
        l.b(new zx4((Object) l, (Object) new bl2(this, w47Var, s47Var, c37Var), (byte) 0), new ig2(this, (byte) 3));
    }

    @Override // i37
    public final void k() {
        g0(1, new h47(this, (byte) 12), ((l37) this.p.b).c(), true);
    }

    public final void k0(final nz6 nz6Var, final boolean z, final boolean z2) {
        g0(31, new u47() { // from class: f47
            @Override // u47
            public final void a(c37 c37Var) {
                v47 v47Var = v47.this;
                mja o = v47Var.j.o(c37Var, dv5.u(nz6Var), -1, -9223372036854775807L);
                h64 h64Var = new h64(v47Var, c37Var, z, z2);
                o.b(new zx4(o, h64Var, (byte) 0), new ig2(v47Var, (byte) 3));
            }
        }, ((l37) this.p.b).c(), false);
    }

    public final boolean l0() {
        d47 d47Var = this.j;
        d47Var.t();
        return this.A.a(17) && d47Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        t7f.c0(this.j.l, runnable);
    }

    @Override // i37
    public final void n() {
        g0(1, new h47(this, (byte) 6), ((l37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        d47 d47Var = this.j;
        v37 v37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((l37) v37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", d47Var.b);
                intent.setComponent(componentName);
                ((l37) v37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(d47Var.f, 0, intent, B));
            }
        }
        gl glVar = this.q;
        if (glVar != null) {
            d47Var.f.unregisterReceiver(glVar);
        }
        hl hlVar = this.o;
        if (hlVar != null && !hlVar.f.getAndSet(true)) {
            hlVar.c.execute(new fl(hlVar, (byte) 0));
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
                cdg.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        l37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        hl hlVar;
        int i;
        dv5 dv5Var = this.y;
        oha ohaVar = this.z;
        lo8 lo8Var = this.A;
        String str = xo2.h;
        bv5 bv5Var = new bv5(4);
        for (int i2 = 0; i2 < dv5Var.size(); i2++) {
            xo2 xo2Var = (xo2) dv5Var.get(i2);
            nha nhaVar = xo2Var.a;
            if ((nhaVar == null || !ohaVar.a.contains(nhaVar)) && ((i = xo2Var.b) == -1 || !lo8Var.a(i))) {
                if (xo2Var.f) {
                    xo2Var = new xo2(xo2Var.a, xo2Var.b, xo2Var.c, new Bundle(xo2Var.d), false, xo2Var.e, xo2Var.g);
                }
                bv5Var.c(xo2Var);
            } else {
                bv5Var.c(xo2Var);
            }
        }
        this.x = xo2.f(bv5Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((hlVar = this.o) != null && hlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !xo2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !xo2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || xo2.b(2, this.x)) ? false : true);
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

    public final void q0(ap8 ap8Var) {
        m0(new p47(this, ap8Var, (byte) 1));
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
        g0(2, new h47(this, (byte) 7), ((l37) this.p.b).c(), true);
    }

    @Override // i37
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
