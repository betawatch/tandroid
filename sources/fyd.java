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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fyd extends ej0 {
    public final Context C;
    public volatile byte D;
    public volatile vpd E;
    public volatile xha F;
    public volatile ScheduledExecutorService G;

    public fyd(wle wleVar, Context context, nk nkVar) {
        super(wleVar, context, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final s2e E(int i) {
        if (!J()) {
            qwd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, kzd.a(-1, "Billing Override Service connection is disconnected."));
            return new h2e(0);
        }
        oj0 oj0Var = new oj0();
        oj0Var.b = this;
        oj0Var.a = i;
        zmf zmfVar = new zmf();
        zmfVar.c = new xvf();
        auf aufVar = new auf(zmfVar);
        zmfVar.b = aufVar;
        zmfVar.a = oj0Var.getClass();
        try {
            zmfVar.a = oj0Var.a(zmfVar);
        } catch (Exception e) {
            sle sleVar = new sle(e);
            ghf ghfVar = qkf.f;
            msf msfVar = aufVar.b;
            if (ghfVar.d(msfVar, null, sleVar)) {
                qkf.d(msfVar);
            }
        }
        return aufVar;
    }

    public final void F(int i, int i2, qj0 qj0Var) {
        int i3 = syd.a;
        xwe b = syd.b(i, i2, qj0Var, null, vze.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.B(b);
    }

    public final void G(int i, fw2 fw2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        s2e E = E(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!E.isDone()) {
            m4e m4eVar = new m4e();
            m4eVar.n = E;
            v3e v3eVar = new v3e();
            v3eVar.b = m4eVar;
            m4eVar.r = scheduledExecutorService.schedule(v3eVar, 28500L, timeUnit);
            E.c(v3eVar, u0e.a);
            E = m4eVar;
        }
        j68 j68Var = new j68(this, i, fw2Var, runnable);
        E.c(new n1e(E, j68Var, (byte) 0), e());
    }

    public final synchronized boolean J() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // ej0
    public final void a(cw2 cw2Var, dw2 dw2Var) {
        G(4, new wr4(cw2Var, dw2Var), new b02(this, cw2Var, dw2Var, false, (byte) 7));
    }

    @Override // ej0
    public final qj0 b(Activity activity, pj0 pj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(sv7.m1, 28, kzd.p);
            qwd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, kzd.p);
            qwd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            qj0 a = kzd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, pj0Var);
        } catch (Exception e3) {
            qj0 qj0Var = kzd.f;
            F(sv7.n1, 2, qj0Var);
            qwd.i("BillingClientTesting", "An internal error occurred.", e3);
            return qj0Var;
        }
    }

    @Override // ej0
    public final void c(a09 a09Var, mh0 mh0Var) {
        G(7, new wr4((Object) mh0Var, (byte) 2), new b02(this, a09Var, mh0Var, false, (byte) 6));
    }

    @Override // ej0
    public final void d(mj0 mj0Var) {
        synchronized (this) {
            if (J()) {
                qwd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = syd.a;
                xxe c = syd.c(26, vze.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                sgc sgcVar = this.h;
                sgcVar.getClass();
                try {
                    sgcVar.K(c, (d1f) sgcVar.b);
                } catch (Throwable th) {
                    qwd.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    qwd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    qwd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, kzd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    qwd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new xha(this, (byte) 2);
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
                                qwd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    qwd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    qwd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    qwd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, kzd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(mj0Var, 0);
    }

    public fyd(wle wleVar, Context context, mj0 mj0Var, nk nkVar) {
        super(wleVar, context, mj0Var, nkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
