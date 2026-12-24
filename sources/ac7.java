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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ac7 extends na7 {
    public static final int B;
    public ax8 A;
    public final bb7 g;
    public final ru h;
    public final ru i;
    public final ib7 j;
    public final n4a k;
    public final u90 l;
    public final c1 m;
    public final boolean n;
    public final wl o;
    public final ab7 p;
    public final vl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public u90 u;
    public byte v;
    public final Bundle w;
    public b16 x;
    public b16 y;
    public esa z;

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
    public ac7(ib7 ib7Var, Uri uri, Handler handler, Bundle bundle, zq9 zq9Var, zq9 zq9Var2, esa esaVar, ax8 ax8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        PendingIntent foregroundService;
        ab7 ab7Var;
        ComponentName componentName2;
        PendingIntent pendingIntent;
        String str;
        Bundle bundle3;
        this.j = ib7Var;
        boolean z2 = true;
        this.s = true;
        this.x = zq9Var;
        this.y = zq9Var2;
        this.z = esaVar;
        this.A = ax8Var;
        this.w = new Bundle(bundle2);
        this.h = new ru(0);
        this.i = new ru(0);
        Context context = ib7Var.f;
        this.k = n4a.W(context);
        this.l = new u90(this);
        bb7 bb7Var = new bb7(ib7Var);
        this.g = bb7Var;
        this.t = 300000;
        this.m = new c1(ib7Var.l.getLooper(), bb7Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str2 = ayc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str3 = Build.MANUFACTURER;
                if (str3.equals("Google") || str3.equals("motorola") || str3.equals("vivo") || str3.equals("Sony") || str3.equals("Nothing") || str3.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!zq9Var2.isEmpty()) {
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
                            j3e.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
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
                        String str4 = ayc.a;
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
                    String join = TextUtils.join(".", new String[]{"androidx.media3.session.id", ib7Var.i});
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
                    ab7Var = new ab7(context, str, componentName2, pendingIntent, bundle3);
                    this.p = ab7Var;
                    if (i >= 31 && componentName != null) {
                        m00.C(ab7Var, componentName);
                    }
                    ab7Var.N(this, handler);
                    this.o = z ? new wl(context, new jb7(this, (byte) 0)) : null;
                }
            }
        }
        z = false;
        this.n = z;
        if (!zq9Var2.isEmpty()) {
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
        String join2 = TextUtils.join(".", new String[]{"androidx.media3.session.id", ib7Var.i});
        if (i >= 31) {
        }
        ab7Var = new ab7(context, str, componentName2, pendingIntent, bundle3);
        this.p = ab7Var;
        if (i >= 31) {
            m00.C(ab7Var, componentName);
        }
        ab7Var.N(this, handler);
        this.o = z ? new wl(context, new jb7(this, (byte) 0)) : null;
    }

    public static s67 e0(String str, Uri uri, String str2, Bundle bundle) {
        f67 f67Var = new f67();
        if (str == null) {
            str = "";
        }
        f67Var.b = str;
        b73 b73Var = new b73((byte) 22, false);
        b73Var.b = uri;
        b73Var.c = str2;
        b73Var.d = bundle;
        f67Var.m = new o67(b73Var);
        return f67Var.a();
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

    @Override // na7
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // na7
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // na7
    public final void E(a67 a67Var) {
        if (a67Var == null) {
            return;
        }
        g0(20, new rb7(this, a67Var, (byte) 1), ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void F() {
        g0(11, new mb7(this, (byte) 4), ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void G(long j) {
        g0(5, new lb7(this, j, (byte) 1), ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new zb7() { // from class: vb7
            @Override // zb7
            public final void a(ha7 ha7Var) {
                ib7 ib7Var = ac7.this.j;
                ib7Var.t();
                ib7Var.t.e(f);
            }
        }, ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void K(qk9 qk9Var) {
        L(qk9Var);
    }

    @Override // na7
    public final void L(qk9 qk9Var) {
        ok9 c = sf6.c(qk9Var);
        if (c != null) {
            h0(null, 40010, new mb7(this, c), ((qa7) this.p.b).c());
            return;
        }
        j3e.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + qk9Var);
    }

    @Override // na7
    public final void M(int i) {
        g0(15, new ob7(this, i, (byte) 0), ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void P(int i) {
        g0(14, new ob7(this, i, (byte) 1), ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void S() {
        ib7 ib7Var = this.j;
        ib7Var.t();
        boolean m0 = ib7Var.t.m0(9);
        ab7 ab7Var = this.p;
        if (m0) {
            g0(9, new mb7(this, (byte) 10), ((qa7) ab7Var.b).c(), true);
        } else {
            g0(8, new mb7(this, (byte) 11), ((qa7) ab7Var.b).c(), true);
        }
    }

    @Override // na7
    public final void V() {
        ib7 ib7Var = this.j;
        ib7Var.t();
        boolean m0 = ib7Var.t.m0(7);
        ab7 ab7Var = this.p;
        if (m0) {
            g0(7, new mb7(this, (byte) 2), ((qa7) ab7Var.b).c(), true);
        } else {
            g0(6, new mb7(this, (byte) 3), ((qa7) ab7Var.b).c(), true);
        }
    }

    @Override // na7
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new lb7(this, j, (byte) 0), ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void b0() {
        g0(3, new mb7(this, (byte) 8), ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void c(a67 a67Var) {
        if (a67Var != null) {
            g0(20, new nb7(this, a67Var, -1), ((qa7) this.p.b).c(), false);
        }
    }

    @Override // na7
    public final void d(a67 a67Var, int i) {
        if (a67Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new nb7(this, a67Var, i), ((qa7) this.p.b).c(), false);
            }
        }
    }

    @Override // na7
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final dsa dsaVar = new dsa(str, Bundle.EMPTY);
            h0(dsaVar, 0, new zb7(dsaVar, bundle, resultReceiver) { // from class: pb7
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // zb7
                public final void a(ha7 ha7Var) {
                    ib7 ib7Var = ac7.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    q06 m = ib7Var.m(ha7Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new kt6(m, resultReceiver2, (byte) 28), iv3.a);
                    }
                }
            }, ((qa7) this.p.b).c());
            return;
        }
        gta gtaVar = this.j.j;
        gtaVar.getClass();
        Bundle bundle2 = new Bundle();
        hta htaVar = gtaVar.a;
        bundle2.putInt(gta.b, 0);
        String str2 = gta.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(hta.f, htaVar.a);
        bundle3.putInt(hta.g, 0);
        bundle3.putInt(hta.h, 1011001300);
        bundle3.putString(hta.i, htaVar.b);
        bundle3.putString(hta.j, "");
        bundle3.putBinder(hta.l, htaVar.c);
        bundle3.putParcelable(hta.k, null);
        bundle3.putBundle(hta.m, htaVar.d);
        bundle3.putInt(hta.n, 10);
        MediaSession.Token token = htaVar.e;
        if (token != null) {
            bundle3.putParcelable(hta.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final sw8 f0(px8 px8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        jd4 U = px8Var.U();
        boolean z = px8Var.m0(16) && !px8Var.P0();
        boolean z2 = U != null || ayc.i0(px8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = sf6.a;
            if (px8Var.U() != null) {
                i = 7;
            } else {
                int h = px8Var.h();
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
                        wo6.j(dg9.m(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        ax8 a = eif.a(this.A, px8Var.q());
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
        sw8 sw8Var = obj;
        if (!this.y.isEmpty() && ur2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && ur2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (px8Var.m0(17)) {
            int l0 = px8Var.l0();
            int i8 = sf6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = px8Var.j().a;
        float f2 = (px8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        s67 S0 = px8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = px8Var.k();
            j6 = px8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            ur2 ur2Var = (ur2) this.x.get(i9);
            dsa dsaVar = ur2Var.a;
            Bundle bundle2 = ur2Var.d;
            if (dsaVar != null) {
                Bundle bundle3 = dsaVar.c;
                String str3 = dsaVar.b;
                if (ur2Var.f && dsaVar.a == 0) {
                    esa esaVar = this.z;
                    if ((dsaVar != null && esaVar.a.contains(dsaVar)) || (((i5 = ur2Var.b) != -1 && a.a(i5)) || ur2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            wo6.j("You must specify an action to build a CustomAction");
                            return sw8Var;
                        }
                        wo6.j("You must specify a name to build a CustomAction");
                        return sw8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = sf6.a;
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
            str = sw8Var;
            i3 = 0;
        }
        return new sw8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // na7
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
        dsa dsaVar = new dsa(str, bundle);
        boolean i = ur2.i(str);
        ab7 ab7Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(dsaVar, 0, new mb7(this, dsaVar, bundle), ((qa7) ab7Var.b).c());
            return;
        }
        try {
            ur2 c = ur2.c(dsaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                j3e.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            dsa dsaVar2 = c.a;
            if (dsaVar2 != null) {
                alf.q(dsaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new mb7(this, (ok9) obj), ((qa7) ab7Var.b).c());
                return;
            }
            ib7 ib7Var = this.j;
            ib7Var.t();
            px8 px8Var = ib7Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!px8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new mb7(this, (byte) 6), ((qa7) ab7Var.b).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new rb7(this, c, objArr == true ? 1 : 0), ((qa7) ab7Var.b).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((s67) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            j3e.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(dsaVar.b), e);
        }
    }

    public final void g0(int i, zb7 zb7Var, bc7 bc7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (bc7Var != null) {
            m0(new tq3(this, bc7Var, i, zb7Var, z));
            return;
        }
        j3e.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // na7
    public final void h() {
        g0(12, new mb7(this, (byte) 5), ((qa7) this.p.b).c(), true);
    }

    public final void h0(final dsa dsaVar, final int i, final zb7 zb7Var, final bc7 bc7Var) {
        if (bc7Var != null) {
            m0(new Runnable() { // from class: qb7
                @Override // java.lang.Runnable
                public final void run() {
                    final ac7 ac7Var = ac7.this;
                    final dsa dsaVar2 = dsaVar;
                    final char c = i;
                    final zb7 zb7Var2 = zb7Var;
                    ac7Var.j0(bc7Var, new zb7() { // from class: tb7
                        @Override // zb7
                        public final void a(ha7 ha7Var) {
                            zb7 zb7Var3 = zb7Var2;
                            bb7 bb7Var = ac7.this.g;
                            dsa dsaVar3 = dsaVar2;
                            if (dsaVar3 != null) {
                                if (!bb7Var.g0(ha7Var, dsaVar3)) {
                                    return;
                                }
                            } else if (!bb7Var.f0(ha7Var, c)) {
                                return;
                            }
                            try {
                                zb7Var3.a(ha7Var);
                            } catch (RemoteException e) {
                                j3e.h("MediaSessionLegacyStub", "Exception in " + ha7Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = dsaVar;
        if (dsaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        j3e.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // na7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        bc7 c = ((qa7) this.p.b).c();
        c.getClass();
        ha7 ha7Var = new ha7(c, 0, 0, false, null, Bundle.EMPTY);
        ib7 ib7Var = this.j;
        ac7 ac7Var = ib7Var.h;
        Context context = ib7Var.f;
        fb7 fb7Var = ib7Var.d;
        KeyEvent a = n6f.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            ib7Var.t();
            ib7Var.e.getClass();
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
            yt6 yt6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                yt6 yt6Var2 = fb7Var.a;
                if (yt6Var2 != null) {
                    fb7Var.removeCallbacks(yt6Var2);
                    yt6 yt6Var3 = fb7Var.a;
                    fb7Var.a = null;
                    yt6Var = yt6Var3;
                }
                if (yt6Var != null) {
                    ayc.c0(fb7Var, yt6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                yt6 yt6Var4 = fb7Var.a;
                if (yt6Var4 != null) {
                    fb7Var.removeCallbacks(yt6Var4);
                    yt6 yt6Var5 = fb7Var.a;
                    fb7Var.a = null;
                    yt6Var = yt6Var5;
                }
                if (yt6Var != null) {
                    ayc.c0(fb7Var, yt6Var);
                }
            } else {
                yt6 yt6Var6 = fb7Var.a;
                if (yt6Var6 == null) {
                    yt6 yt6Var7 = new yt6((Object) fb7Var, (Object) ha7Var, (Object) a, (byte) 16);
                    fb7Var.a = yt6Var7;
                    fb7Var.postDelayed(yt6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (yt6Var6 != null) {
                    fb7Var.removeCallbacks(yt6Var6);
                    fb7Var.a = null;
                }
                z = true;
                if (!ib7Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || ib7Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    ac7Var.S();
                    return true;
                }
            }
            z = false;
            if (!ib7Var.x) {
            }
        }
        return false;
    }

    public final void j0(bc7 bc7Var, zb7 zb7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((qa7) this.p.b).a.isActive()) {
            j3e.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + bc7Var.a.b);
            return;
        }
        ha7 R = this.g.R(bc7Var);
        if (R != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, R);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, R), j);
            try {
                zb7Var.a(R);
                return;
            } catch (RemoteException e) {
                j3e.h("MediaSessionLegacyStub", "Exception in " + R, e);
                return;
            }
        }
        if (this.h.containsKey(bc7Var)) {
            List list = (List) this.i.get(bc7Var);
            list.getClass();
            list.add(zb7Var);
            return;
        }
        xb7 xb7Var = new xb7(bc7Var);
        ha7 ha7Var = new ha7(bc7Var, 0, 0, this.k.X(bc7Var), xb7Var, Bundle.EMPTY);
        dl6 l = this.j.l(ha7Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(zb7Var);
        this.i.put(bc7Var, arrayList);
        l.b(new f25((Object) l, (Object) new b73(this, bc7Var, xb7Var, ha7Var), (byte) 0), new dj2(this, (byte) 3));
    }

    @Override // na7
    public final void k() {
        g0(1, new mb7(this, (byte) 12), ((qa7) this.p.b).c(), true);
    }

    public final void k0(final s67 s67Var, final boolean z, final boolean z2) {
        g0(31, new zb7() { // from class: kb7
            @Override // zb7
            public final void a(ha7 ha7Var) {
                ac7 ac7Var = ac7.this;
                dua o = ac7Var.j.o(ha7Var, b16.u(s67Var), -1, -9223372036854775807L);
                da4 da4Var = new da4(ac7Var, ha7Var, z, z2);
                o.b(new f25(o, da4Var, (byte) 0), new dj2(ac7Var, (byte) 3));
            }
        }, ((qa7) this.p.b).c(), false);
    }

    public final boolean l0() {
        ib7 ib7Var = this.j;
        ib7Var.t();
        return this.A.a(17) && ib7Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        ayc.c0(this.j.l, runnable);
    }

    @Override // na7
    public final void n() {
        g0(1, new mb7(this, (byte) 6), ((qa7) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        ib7 ib7Var = this.j;
        ab7 ab7Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((qa7) ab7Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", ib7Var.b);
                intent.setComponent(componentName);
                ((qa7) ab7Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(ib7Var.f, 0, intent, B));
            }
        }
        vl vlVar = this.q;
        if (vlVar != null) {
            ib7Var.f.unregisterReceiver(vlVar);
        }
        wl wlVar = this.o;
        if (wlVar != null && !wlVar.f.getAndSet(true)) {
            wlVar.c.execute(new ul(wlVar, (byte) 0));
        }
        qa7 qa7Var = (qa7) ab7Var.b;
        MediaSession mediaSession = qa7Var.a;
        qa7Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                j3e.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        qa7Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        wl wlVar;
        int i;
        b16 b16Var = this.y;
        esa esaVar = this.z;
        ax8 ax8Var = this.A;
        String str = ur2.h;
        z06 z06Var = new z06(4);
        for (int i2 = 0; i2 < b16Var.size(); i2++) {
            ur2 ur2Var = (ur2) b16Var.get(i2);
            dsa dsaVar = ur2Var.a;
            if ((dsaVar == null || !esaVar.a.contains(dsaVar)) && ((i = ur2Var.b) == -1 || !ax8Var.a(i))) {
                if (ur2Var.f) {
                    ur2Var = new ur2(ur2Var.a, ur2Var.b, ur2Var.c, new Bundle(ur2Var.d), false, ur2Var.e, ur2Var.g);
                }
                z06Var.c(ur2Var);
            } else {
                z06Var.c(ur2Var);
            }
        }
        this.x = ur2.f(z06Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((wlVar = this.o) != null && wlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !ur2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !ur2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || ur2.b(2, this.x)) ? false : true);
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
        ((qa7) this.p.b).a.setExtras(bundle);
    }

    @Override // na7
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(px8 px8Var) {
        m0(new ub7(this, px8Var, (byte) 1));
    }

    @Override // na7
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // na7
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // na7
    public final void w() {
        g0(2, new mb7(this, (byte) 7), ((qa7) this.p.b).c(), true);
    }

    @Override // na7
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
