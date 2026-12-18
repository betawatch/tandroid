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
import android.os.Looper;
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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class na7 extends b97 {
    public static final int B;
    public nv8 A;
    public final p97 g;
    public final rt h;
    public final rt i;
    public final w97 j;
    public final y2a k;
    public final u80 l;
    public final c1 m;
    public final boolean n;
    public final wk o;
    public final o97 p;
    public final vk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public u80 u;
    public byte v;
    public final Bundle w;
    public uz5 x;
    public uz5 y;
    public nqa z;

    static {
        B = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public na7(w97 w97Var, Uri uri, Handler handler, Bundle bundle, hp9 hp9Var, hp9 hp9Var2, nqa nqaVar, nv8 nv8Var, Bundle bundle2) {
        super((byte) 0);
        boolean z;
        List<ResolveInfo> queryBroadcastReceivers;
        ComponentName componentName;
        ComponentName i0;
        boolean z2;
        PendingIntent foregroundService;
        String join;
        e97 e97Var;
        this.j = w97Var;
        this.s = true;
        this.x = hp9Var;
        this.y = hp9Var2;
        this.z = nqaVar;
        this.A = nv8Var;
        this.w = new Bundle(bundle2);
        this.h = new rt(0);
        this.i = new rt(0);
        Context context = w97Var.f;
        this.k = y2a.W(context);
        this.l = new u80(this);
        p97 p97Var = new p97(w97Var);
        this.g = p97Var;
        this.t = 300000;
        this.m = new c1(w97Var.l.getLooper(), p97Var, (byte) 13);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            String str = ovc.a;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                String str2 = Build.MANUFACTURER;
                if (str2.equals("Google") || str2.equals("motorola") || str2.equals("vivo") || str2.equals("Sony") || str2.equals("Nothing") || str2.equals("unknown")) {
                    z = true;
                    this.n = z;
                    if (!hp9Var2.isEmpty()) {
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
                            v0e.g("MediaSessionLegacyStub", "Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + queryBroadcastReceivers.size() + ". Using runtime media button receiver instead.");
                        }
                        componentName = null;
                    }
                    this.r = componentName;
                    if (componentName != null || i < 31) {
                        i0 = i0(context, "androidx.media3.session.MediaLibraryService");
                        i0 = i0 == null ? i0(context, "androidx.media3.session.MediaSessionService") : i0;
                        z2 = i0 == null && !i0.equals(componentName);
                    } else {
                        z2 = false;
                        i0 = componentName;
                    }
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
                    if (i0 != null) {
                        vk vkVar = new vk(this, (byte) 9);
                        this.q = vkVar;
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
                        String scheme = uri.getScheme();
                        String str3 = ovc.a;
                        intentFilter.addDataScheme(scheme);
                        if (i < 33) {
                            context.registerReceiver(vkVar, intentFilter);
                        } else {
                            context.registerReceiver(vkVar, intentFilter, 4);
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
                    join = TextUtils.join(".", new String[]{"androidx.media3.session.id", w97Var.i});
                    if (i >= 31) {
                        foregroundService = null;
                        i0 = null;
                    }
                    o97 o97Var = new o97();
                    if (!TextUtils.isEmpty(join)) {
                        nn6.k("tag must not be null or empty");
                        throw null;
                    }
                    if (i0 == null) {
                        int i3 = lc7.b;
                        Intent intent3 = new Intent("android.intent.action.MEDIA_BUTTON");
                        intent3.setPackage(context.getPackageName());
                        List<ResolveInfo> queryBroadcastReceivers2 = context.getPackageManager().queryBroadcastReceivers(intent3, 0);
                        if (queryBroadcastReceivers2.size() == 1) {
                            ActivityInfo activityInfo2 = queryBroadcastReceivers2.get(0).activityInfo;
                            i0 = new ComponentName(activityInfo2.packageName, activityInfo2.name);
                        } else {
                            if (queryBroadcastReceivers2.size() > 1) {
                                v0e.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                            }
                            i0 = null;
                        }
                        if (i0 == null) {
                            v0e.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
                        }
                    }
                    if (i0 != null && foregroundService == null) {
                        Intent intent4 = new Intent("android.intent.action.MEDIA_BUTTON");
                        intent4.setComponent(i0);
                        foregroundService = PendingIntent.getBroadcast(context, 0, intent4, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
                    }
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 37) {
                        e97Var = new j97(context, join, bundle);
                        o97Var.a = e97Var;
                    } else if (i4 >= 29) {
                        e97Var = new h97(context, join, bundle);
                        o97Var.a = e97Var;
                    } else if (i4 >= 28) {
                        e97Var = new f97(context, join, bundle);
                        o97Var.a = e97Var;
                    } else {
                        e97Var = new e97(context, join, bundle);
                        o97Var.a = e97Var;
                    }
                    Looper myLooper = Looper.myLooper();
                    o97Var.S(new y87((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
                    e97Var.a.setMediaButtonReceiver(foregroundService);
                    o97Var.b = new br4(context, o97Var);
                    this.p = o97Var;
                    if (i >= 31 && componentName != null) {
                        kz.C(o97Var, componentName);
                    }
                    o97Var.S(this, handler);
                    this.o = z ? new wk(context, new x97(this, (byte) 0)) : null;
                    return;
                }
            }
        }
        z = false;
        this.n = z;
        if (!hp9Var2.isEmpty()) {
        }
        PackageManager packageManager2 = context.getPackageManager();
        Intent intent5 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent5.setPackage(context.getPackageName());
        queryBroadcastReceivers = packageManager2.queryBroadcastReceivers(intent5, 0);
        if (queryBroadcastReceivers.size() != 1) {
        }
        this.r = componentName;
        if (componentName != null) {
        }
        i0 = i0(context, "androidx.media3.session.MediaLibraryService");
        if (i0 == null) {
        }
        if (i0 == null) {
        }
        Intent intent22 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (i0 != null) {
        }
        join = TextUtils.join(".", new String[]{"androidx.media3.session.id", w97Var.i});
        if (i >= 31) {
        }
        o97 o97Var2 = new o97();
        if (!TextUtils.isEmpty(join)) {
        }
    }

    public static g57 e0(String str, Uri uri, String str2, Bundle bundle) {
        t47 t47Var = new t47();
        if (str == null) {
            str = "";
        }
        t47Var.b = str;
        re3 re3Var = new re3((byte) 21, false);
        re3Var.b = uri;
        re3Var.c = str2;
        re3Var.d = bundle;
        t47Var.m = new c57(re3Var);
        return t47Var.a();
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

    @Override // b97
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override // b97
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override // b97
    public final void E(o47 o47Var) {
        if (o47Var == null) {
            return;
        }
        g0(20, new fa7(this, o47Var, (byte) 1), ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void F() {
        g0(11, new aa7(this, (byte) 4), ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void G(long j) {
        g0(5, new z97(this, j, (byte) 1), ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new ma7() { // from class: ja7
            @Override // ma7
            public final void a(v87 v87Var) {
                w97 w97Var = na7.this.j;
                w97Var.t();
                w97Var.t.e(f);
            }
        }, ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void K(vi9 vi9Var) {
        L(vi9Var);
    }

    @Override // b97
    public final void L(vi9 vi9Var) {
        ti9 c = je6.c(vi9Var);
        if (c != null) {
            h0(null, 40010, new aa7(this, c), ((e97) this.p.a).c());
            return;
        }
        v0e.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + vi9Var);
    }

    @Override // b97
    public final void M(int i) {
        g0(15, new ca7(this, i, (byte) 0), ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void P(int i) {
        g0(14, new ca7(this, i, (byte) 1), ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void S() {
        w97 w97Var = this.j;
        w97Var.t();
        boolean m0 = w97Var.t.m0(9);
        o97 o97Var = this.p;
        if (m0) {
            g0(9, new aa7(this, (byte) 10), ((e97) o97Var.a).c(), true);
        } else {
            g0(8, new aa7(this, (byte) 11), ((e97) o97Var.a).c(), true);
        }
    }

    @Override // b97
    public final void V() {
        w97 w97Var = this.j;
        w97Var.t();
        boolean m0 = w97Var.t.m0(7);
        o97 o97Var = this.p;
        if (m0) {
            g0(7, new aa7(this, (byte) 2), ((e97) o97Var.a).c(), true);
        } else {
            g0(6, new aa7(this, (byte) 3), ((e97) o97Var.a).c(), true);
        }
    }

    @Override // b97
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new z97(this, j, (byte) 0), ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void b0() {
        g0(3, new aa7(this, (byte) 8), ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void c(o47 o47Var) {
        if (o47Var != null) {
            g0(20, new ba7(this, o47Var, -1), ((e97) this.p.a).c(), false);
        }
    }

    @Override // b97
    public final void d(o47 o47Var, int i) {
        if (o47Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new ba7(this, o47Var, i), ((e97) this.p.a).c(), false);
            }
        }
    }

    @Override // b97
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (!str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") || resultReceiver == null) {
            final mqa mqaVar = new mqa(str, Bundle.EMPTY);
            h0(mqaVar, 0, new ma7(mqaVar, bundle, resultReceiver) { // from class: da7
                public final /* synthetic */ Bundle b;
                public final /* synthetic */ ResultReceiver c;

                {
                    this.b = bundle;
                    this.c = resultReceiver;
                }

                @Override // ma7
                public final void a(v87 v87Var) {
                    w97 w97Var = na7.this.j;
                    if (this.b == null) {
                        Bundle bundle2 = Bundle.EMPTY;
                    }
                    jz5 m = w97Var.m(v87Var);
                    ResultReceiver resultReceiver2 = this.c;
                    if (resultReceiver2 != null) {
                        m.b(new ps6(m, resultReceiver2, (byte) 26), bu3.a);
                    }
                }
            }, ((e97) this.p.a).c());
            return;
        }
        pra praVar = this.j.j;
        praVar.getClass();
        Bundle bundle2 = new Bundle();
        qra qraVar = praVar.a;
        bundle2.putInt(pra.b, 0);
        String str2 = pra.c;
        Bundle bundle3 = new Bundle();
        bundle3.putInt(qra.f, qraVar.a);
        bundle3.putInt(qra.g, 0);
        bundle3.putInt(qra.h, 1011001300);
        bundle3.putString(qra.i, qraVar.b);
        bundle3.putString(qra.j, "");
        bundle3.putBinder(qra.l, qraVar.c);
        bundle3.putParcelable(qra.k, null);
        bundle3.putBundle(qra.m, qraVar.d);
        bundle3.putInt(qra.n, 10);
        MediaSession.Token token = qraVar.e;
        if (token != null) {
            bundle3.putParcelable(qra.o, token);
        }
        bundle2.putBundle(str2, bundle3);
        resultReceiver.send(0, bundle2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final fv8 f0(cw8 cw8Var) {
        int i;
        int i2;
        long j;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        dc4 U = cw8Var.U();
        boolean z = cw8Var.m0(16) && !cw8Var.P0();
        boolean z2 = U != null || ovc.i0(cw8Var, this.s);
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = je6.a;
            if (cw8Var.U() != null) {
                i = 7;
            } else {
                int h = cw8Var.h();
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
                        nn6.k(le9.l(h, "Unrecognized State: "));
                        return null;
                    }
                    i = 1;
                }
            }
            i2 = i;
        }
        nv8 a = rff.a(this.A, cw8Var.q());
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
        fv8 fv8Var = obj;
        if (!this.y.isEmpty() && rq2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && rq2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (cw8Var.m0(17)) {
            int l0 = cw8Var.l0();
            int i8 = je6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f = cw8Var.j().a;
        float f2 = (cw8Var.g() && z) ? f : 0.0f;
        Bundle bundle = U != null ? new Bundle(U.c) : new Bundle();
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f);
        g57 S0 = cw8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            long k = cw8Var.k();
            j6 = cw8Var.b0();
            j2 = k;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            rq2 rq2Var = (rq2) this.x.get(i9);
            mqa mqaVar = rq2Var.a;
            Bundle bundle2 = rq2Var.d;
            if (mqaVar != null) {
                Bundle bundle3 = mqaVar.c;
                String str3 = mqaVar.b;
                if (rq2Var.f && mqaVar.a == 0) {
                    nqa nqaVar = this.z;
                    if ((mqaVar != null && nqaVar.a.contains(mqaVar)) || (((i5 = rq2Var.b) != -1 && a.a(i5)) || rq2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (TextUtils.isEmpty(str3)) {
                            nn6.k("You must specify an action to build a CustomAction");
                            return fv8Var;
                        }
                        nn6.k("You must specify a name to build a CustomAction");
                        return fv8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = je6.a;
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
            str = fv8Var;
            i3 = 0;
        }
        return new fv8(i2, j2, j6, f2, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    @Override // b97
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
        mqa mqaVar = new mqa(str, bundle);
        boolean i = rq2.i(str);
        o97 o97Var = this.p;
        Object[] objArr = 0;
        if (!i) {
            h0(mqaVar, 0, new aa7(this, mqaVar, bundle), ((e97) o97Var.a).c());
            return;
        }
        try {
            rq2 c = rq2.c(mqaVar);
            int i2 = c.b;
            Object obj = c.g;
            if (!c.a()) {
                v0e.g("MediaSessionLegacyStub", "Can't execute predefined custom command: ".concat(str));
                return;
            }
            mqa mqaVar2 = c.a;
            if (mqaVar2 != null) {
                nif.q(mqaVar2.a == 40010);
                obj.getClass();
                h0(null, 40010, new aa7(this, (ti9) obj), ((e97) o97Var.a).c());
                return;
            }
            w97 w97Var = this.j;
            w97Var.t();
            cw8 cw8Var = w97Var.t;
            if (i2 == 1) {
                if (obj != null) {
                    z = ((Boolean) obj).booleanValue();
                } else if (!cw8Var.s()) {
                    z = true;
                }
                if (!z) {
                    g0(1, new aa7(this, (byte) 6), ((e97) o97Var.a).c(), false);
                    return;
                } else if (i2 != 31) {
                    g0(i2, new fa7(this, c, objArr == true ? 1 : 0), ((e97) o97Var.a).c(), true);
                    return;
                } else {
                    obj.getClass();
                    k0((g57) obj, false, false);
                    return;
                }
            }
            z = false;
            if (!z) {
            }
        } catch (RuntimeException e) {
            v0e.h("MediaSessionLegacyStub", "Failed to convert predefined custom command: ".concat(mqaVar.b), e);
        }
    }

    public final void g0(int i, ma7 ma7Var, oa7 oa7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (oa7Var != null) {
            m0(new np3(this, oa7Var, i, ma7Var, z));
            return;
        }
        v0e.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
    }

    @Override // b97
    public final void h() {
        g0(12, new aa7(this, (byte) 5), ((e97) this.p.a).c(), true);
    }

    public final void h0(final mqa mqaVar, final int i, final ma7 ma7Var, final oa7 oa7Var) {
        if (oa7Var != null) {
            m0(new Runnable() { // from class: ea7
                @Override // java.lang.Runnable
                public final void run() {
                    final na7 na7Var = na7.this;
                    final mqa mqaVar2 = mqaVar;
                    final char c = i;
                    final ma7 ma7Var2 = ma7Var;
                    na7Var.j0(oa7Var, new ma7() { // from class: ha7
                        @Override // ma7
                        public final void a(v87 v87Var) {
                            ma7 ma7Var3 = ma7Var2;
                            p97 p97Var = na7.this.g;
                            mqa mqaVar3 = mqaVar2;
                            if (mqaVar3 != null) {
                                if (!p97Var.f0(v87Var, mqaVar3)) {
                                    return;
                                }
                            } else if (!p97Var.e0(v87Var, c)) {
                                return;
                            }
                            try {
                                ma7Var3.a(v87Var);
                            } catch (RemoteException e) {
                                v0e.h("MediaSessionLegacyStub", "Exception in " + v87Var, e);
                            }
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object obj = mqaVar;
        if (mqaVar == null) {
            obj = Integer.valueOf(i);
        }
        sb.append(obj);
        v0e.b("MediaSessionLegacyStub", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    @Override // b97
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Intent intent) {
        boolean z;
        oa7 c = ((e97) this.p.a).c();
        c.getClass();
        v87 v87Var = new v87(c, 0, 0, false, null, Bundle.EMPTY);
        w97 w97Var = this.j;
        na7 na7Var = w97Var.h;
        Context context = w97Var.f;
        t97 t97Var = w97Var.d;
        KeyEvent a = a4f.a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && a != null)) {
            w97Var.t();
            w97Var.e.getClass();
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
            qs6 qs6Var = null;
            if (keyCode2 != 79 && keyCode2 != 85) {
                qs6 qs6Var2 = t97Var.a;
                if (qs6Var2 != null) {
                    t97Var.removeCallbacks(qs6Var2);
                    qs6 qs6Var3 = t97Var.a;
                    t97Var.a = null;
                    qs6Var = qs6Var3;
                }
                if (qs6Var != null) {
                    ovc.c0(t97Var, qs6Var);
                }
            } else if (hasSystemFeature || a.getRepeatCount() != 0) {
                qs6 qs6Var4 = t97Var.a;
                if (qs6Var4 != null) {
                    t97Var.removeCallbacks(qs6Var4);
                    qs6 qs6Var5 = t97Var.a;
                    t97Var.a = null;
                    qs6Var = qs6Var5;
                }
                if (qs6Var != null) {
                    ovc.c0(t97Var, qs6Var);
                }
            } else {
                qs6 qs6Var6 = t97Var.a;
                if (qs6Var6 == null) {
                    qs6 qs6Var7 = new qs6((Object) t97Var, (Object) v87Var, (Object) a, (byte) 13);
                    t97Var.a = qs6Var7;
                    t97Var.postDelayed(qs6Var7, ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                if (qs6Var6 != null) {
                    t97Var.removeCallbacks(qs6Var6);
                    t97Var.a = null;
                }
                z = true;
                if (!w97Var.x) {
                    boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (a.getRepeatCount() > 0 || w97Var.a(a, z, booleanExtra)) {
                        return true;
                    }
                } else if ((keyCode2 == 85 || keyCode2 == 79) && z) {
                    na7Var.S();
                    return true;
                }
            }
            z = false;
            if (!w97Var.x) {
            }
        }
        return false;
    }

    public final void j0(oa7 oa7Var, ma7 ma7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((e97) this.p.a).a.isActive()) {
            v0e.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + oa7Var.a.b);
            return;
        }
        v87 Q = this.g.Q(oa7Var);
        if (Q != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, Q);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, Q), j);
            try {
                ma7Var.a(Q);
                return;
            } catch (RemoteException e) {
                v0e.h("MediaSessionLegacyStub", "Exception in " + Q, e);
                return;
            }
        }
        if (this.h.containsKey(oa7Var)) {
            List list = (List) this.i.get(oa7Var);
            list.getClass();
            list.add(ma7Var);
            return;
        }
        la7 la7Var = new la7(oa7Var);
        v87 v87Var = new v87(oa7Var, 0, 0, this.k.X(oa7Var), la7Var, Bundle.EMPTY);
        uj6 l = this.j.l(v87Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ma7Var);
        this.i.put(oa7Var, arrayList);
        l.b(new a15((Object) l, (Object) new re3(this, oa7Var, la7Var, v87Var), (byte) 0), new zh2(this, (byte) 3));
    }

    @Override // b97
    public final void k() {
        g0(1, new aa7(this, (byte) 12), ((e97) this.p.a).c(), true);
    }

    public final void k0(final g57 g57Var, final boolean z, final boolean z2) {
        g0(31, new ma7() { // from class: y97
            @Override // ma7
            public final void a(v87 v87Var) {
                na7 na7Var = na7.this;
                msa o = na7Var.j.o(v87Var, uz5.u(g57Var), -1, -9223372036854775807L);
                w84 w84Var = new w84(na7Var, v87Var, z, z2);
                o.b(new a15(o, w84Var, (byte) 0), new zh2(na7Var, (byte) 3));
            }
        }, ((e97) this.p.a).c(), false);
    }

    public final boolean l0() {
        w97 w97Var = this.j;
        w97Var.t();
        return this.A.a(17) && w97Var.t.q().a(17);
    }

    public final void m0(Runnable runnable) {
        ovc.c0(this.j.l, runnable);
    }

    @Override // b97
    public final void n() {
        g0(1, new aa7(this, (byte) 6), ((e97) this.p.a).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        w97 w97Var = this.j;
        o97 o97Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((e97) o97Var.a).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", w97Var.b);
                intent.setComponent(componentName);
                ((e97) o97Var.a).a.setMediaButtonReceiver(PendingIntent.getBroadcast(w97Var.f, 0, intent, B));
            }
        }
        vk vkVar = this.q;
        if (vkVar != null) {
            w97Var.f.unregisterReceiver(vkVar);
        }
        wk wkVar = this.o;
        if (wkVar != null && !wkVar.f.getAndSet(true)) {
            wkVar.c.execute(new uk(wkVar, (byte) 0));
        }
        e97 e97Var = (e97) o97Var.a;
        MediaSession mediaSession = e97Var.a;
        e97Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                v0e.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        e97Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        wk wkVar;
        int i;
        uz5 uz5Var = this.y;
        nqa nqaVar = this.z;
        nv8 nv8Var = this.A;
        String str = rq2.h;
        sz5 sz5Var = new sz5(4);
        for (int i2 = 0; i2 < uz5Var.size(); i2++) {
            rq2 rq2Var = (rq2) uz5Var.get(i2);
            mqa mqaVar = rq2Var.a;
            if ((mqaVar == null || !nqaVar.a.contains(mqaVar)) && ((i = rq2Var.b) == -1 || !nv8Var.a(i))) {
                if (rq2Var.f) {
                    rq2Var = new rq2(rq2Var.a, rq2Var.b, rq2Var.c, new Bundle(rq2Var.d), false, rq2Var.e, rq2Var.g);
                }
                sz5Var.c(rq2Var);
            } else {
                sz5Var.c(rq2Var);
            }
        }
        this.x = rq2.f(sz5Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        if (!z || ((wkVar = this.o) != null && wkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !rq2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !rq2.b(3, this.x));
        } else {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || rq2.b(2, this.x)) ? false : true);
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
        ((e97) this.p.a).a.setExtras(bundle);
    }

    @Override // b97
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(cw8 cw8Var) {
        m0(new ia7(this, cw8Var, (byte) 1));
    }

    @Override // b97
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override // b97
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override // b97
    public final void w() {
        g0(2, new aa7(this, (byte) 7), ((e97) this.p.a).c(), true);
    }

    @Override // b97
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
