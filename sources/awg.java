// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class awg extends oj0 {
    public final Context C;
    public volatile byte D;
    public volatile rng E;
    public volatile pca F;
    public volatile ScheduledExecutorService G;

    public awg(wii wiiVar, Context context, bl blVar) {
        super(wiiVar, context, blVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l0h D(int i) {
        if (!I()) {
            mug.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, exg.a(-1, "Billing Override Service connection is disconnected."));
            return new b0h(0);
        }
        ctg ctgVar = new ctg();
        ctgVar.b = this;
        ctgVar.a = i;
        oki okiVar = new oki();
        okiVar.c = new kti();
        nri nriVar = new nri(okiVar);
        okiVar.b = nriVar;
        okiVar.a = ctg.class;
        try {
            ctgVar.a(okiVar);
            okiVar.a = "billingOverrideService.getBillingOverride";
            return nriVar;
        } catch (Exception e) {
            ljh ljhVar = new ljh(e);
            cji cjiVar = gii.f;
            zpi zpiVar = nriVar.b;
            if (cjiVar.d(zpiVar, null, ljhVar)) {
                gii.d(zpiVar);
            }
            return nriVar;
        }
    }

    public final void E(int i, int i2, zj0 zj0Var) {
        int i3 = nwg.a;
        ouh b = nwg.b(i, i2, zj0Var, null, mxh.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.b(b);
    }

    public final void F(int i, au2 au2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        l0h D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            f2h f2hVar = new f2h();
            f2hVar.n = D;
            cgg cggVar = new cgg();
            cggVar.b = f2hVar;
            f2hVar.r = scheduledExecutorService.schedule(cggVar, 28500L, timeUnit);
            D.c(cggVar, oyg.a);
            D = f2hVar;
        }
        x38 x38Var = new x38(this, i, au2Var, runnable);
        D.c(new hzg((Object) D, (Object) x38Var, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // oj0
    public final void a(xt2 xt2Var, yt2 yt2Var) {
        F(4, new eq4(xt2Var, yt2Var), new ty1(this, xt2Var, yt2Var, false, (byte) 7));
    }

    @Override // oj0
    public final zj0 b(Activity activity, yj0 yj0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(ws7.m1, 28, exg.p);
            mug.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, exg.p);
            mug.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            zj0 a = exg.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, yj0Var);
        } catch (Exception e3) {
            zj0 zj0Var = exg.f;
            E(ws7.n1, 2, zj0Var);
            mug.i("BillingClientTesting", "An internal error occurred.", e3);
            return zj0Var;
        }
    }

    @Override // oj0
    public final void c(m59 m59Var, uf0 uf0Var) {
        F(7, new eq4((Object) uf0Var, (byte) 2), new ty1(this, m59Var, uf0Var, false, (byte) 6));
    }

    @Override // oj0
    public final void d(wj0 wj0Var) {
        synchronized (this) {
            if (I()) {
                mug.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = nwg.a;
                ovh c = nwg.c(26, mxh.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                rpg rpgVar = this.h;
                rpgVar.getClass();
                try {
                    rpgVar.j(c, (uyh) rpgVar.b);
                } catch (Throwable th) {
                    mug.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    mug.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    mug.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, exg.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    mug.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new pca(this, (byte) 2);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    Context context = this.C;
                    List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        i2 = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                mug.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    mug.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    mug.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    mug.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, exg.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(wj0Var);
    }

    public awg(wii wiiVar, Context context, wj0 wj0Var, bl blVar) {
        super(wiiVar, context, wj0Var, blVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
