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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class utd extends ti0 {
    public final Context C;
    public volatile byte D;
    public volatile kld E;
    public volatile gea F;
    public volatile ScheduledExecutorService G;

    public utd(khe kheVar, Context context, bk bkVar) {
        super(kheVar, context, bkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final hyd E(int i) {
        if (!J()) {
            gsd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, zud.a(-1, "Billing Override Service connection is disconnected."));
            return new wxd(0);
        }
        dj0 dj0Var = new dj0();
        dj0Var.b = this;
        dj0Var.a = i;
        pif pifVar = new pif();
        pifVar.c = new mrf();
        ppf ppfVar = new ppf(pifVar);
        pifVar.b = ppfVar;
        pifVar.a = dj0Var.getClass();
        try {
            pifVar.a = dj0Var.a(pifVar);
        } catch (Exception e) {
            hhe hheVar = new hhe(e);
            rcf rcfVar = ggf.f;
            bof bofVar = ppfVar.b;
            if (rcfVar.d(bofVar, null, hheVar)) {
                ggf.d(bofVar);
            }
        }
        return ppfVar;
    }

    public final void F(int i, int i2, fj0 fj0Var) {
        int i3 = hud.a;
        mse b = hud.b(i, i2, fj0Var, null, kve.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.y(b);
    }

    public final void G(int i, mv2 mv2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        hyd E = E(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!E.isDone()) {
            b0e b0eVar = new b0e();
            b0eVar.n = E;
            znd zndVar = new znd();
            zndVar.b = b0eVar;
            b0eVar.r = scheduledExecutorService.schedule(zndVar, 28500L, timeUnit);
            E.c(zndVar, jwd.a);
            E = b0eVar;
        }
        t28 t28Var = new t28(this, i, mv2Var, runnable);
        E.c(new cxd(E, t28Var, (byte) 0), e());
    }

    public final synchronized boolean J() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // ti0
    public final void a(jv2 jv2Var, kv2 kv2Var) {
        G(4, new sq4(jv2Var, kv2Var), new xz1(this, jv2Var, kv2Var, false, (byte) 7));
    }

    @Override // ti0
    public final fj0 b(Activity activity, ej0 ej0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(es7.m1, 28, zud.p);
            gsd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, zud.p);
            gsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            fj0 a = zud.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, ej0Var);
        } catch (Exception e3) {
            fj0 fj0Var = zud.f;
            F(es7.n1, 2, fj0Var);
            gsd.i("BillingClientTesting", "An internal error occurred.", e3);
            return fj0Var;
        }
    }

    @Override // ti0
    public final void c(v59 v59Var, bh0 bh0Var) {
        G(7, new sq4((Object) bh0Var, (byte) 2), new xz1(this, v59Var, bh0Var, false, (byte) 6));
    }

    @Override // ti0
    public final void d(bj0 bj0Var) {
        synchronized (this) {
            if (J()) {
                gsd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = hud.a;
                mte c = hud.c(26, kve.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qib qibVar = this.h;
                qibVar.getClass();
                try {
                    qibVar.J(c, (swe) qibVar.b);
                } catch (Throwable th) {
                    gsd.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    gsd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    gsd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, zud.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    gsd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new gea(this, (byte) 2);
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
                                gsd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    gsd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    gsd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    gsd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, zud.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(bj0Var, 0);
    }

    public utd(khe kheVar, Context context, bj0 bj0Var, bk bkVar) {
        super(kheVar, context, bj0Var, bkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
