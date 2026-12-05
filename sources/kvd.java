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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kvd extends ti0 {
    public final Context C;
    public volatile byte D;
    public volatile and E;
    public volatile nfa F;
    public volatile ScheduledExecutorService G;

    public kvd(aje ajeVar, Context context, bk bkVar) {
        super(ajeVar, context, bkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final xzd E(int i) {
        if (!J()) {
            wtd.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, pwd.a(-1, "Billing Override Service connection is disconnected."));
            return new mzd(0);
        }
        dj0 dj0Var = new dj0();
        dj0Var.b = this;
        dj0Var.a = i;
        ekf ekfVar = new ekf();
        ekfVar.c = new btf();
        erf erfVar = new erf(ekfVar);
        ekfVar.b = erfVar;
        ekfVar.a = dj0Var.getClass();
        try {
            ekfVar.a = dj0Var.a(ekfVar);
        } catch (Exception e) {
            xie xieVar = new xie(e);
            jef jefVar = vhf.f;
            qpf qpfVar = erfVar.b;
            if (jefVar.d(qpfVar, null, xieVar)) {
                vhf.d(qpfVar);
            }
        }
        return erfVar;
    }

    public final void F(int i, int i2, fj0 fj0Var) {
        int i3 = xvd.a;
        cue b = xvd.b(i, i2, fj0Var, null, bxe.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.D(b);
    }

    public final void G(int i, lv2 lv2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        xzd E = E(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!E.isDone()) {
            r1e r1eVar = new r1e();
            r1eVar.n = E;
            ppd ppdVar = new ppd();
            ppdVar.b = r1eVar;
            r1eVar.r = scheduledExecutorService.schedule(ppdVar, 28500L, timeUnit);
            E.c(ppdVar, zxd.a);
            E = r1eVar;
        }
        b48 b48Var = new b48(this, i, lv2Var, runnable);
        E.c(new syd(E, b48Var, (byte) 0), e());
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
    public final void a(iv2 iv2Var, jv2 jv2Var) {
        G(4, new ar4(iv2Var, jv2Var), new wz1(this, iv2Var, jv2Var, false, (byte) 7));
    }

    @Override // ti0
    public final fj0 b(Activity activity, ej0 ej0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(rt7.m1, 28, pwd.p);
            wtd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, pwd.p);
            wtd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            fj0 a = pwd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, ej0Var);
        } catch (Exception e3) {
            fj0 fj0Var = pwd.f;
            F(rt7.n1, 2, fj0Var);
            wtd.i("BillingClientTesting", "An internal error occurred.", e3);
            return fj0Var;
        }
    }

    @Override // ti0
    public final void c(ct8 ct8Var, bh0 bh0Var) {
        G(7, new ar4((Object) bh0Var, (byte) 2), new wz1(this, ct8Var, bh0Var, false, (byte) 6));
    }

    @Override // ti0
    public final void d(bj0 bj0Var) {
        synchronized (this) {
            if (J()) {
                wtd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = xvd.a;
                cve c = xvd.c(26, bxe.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                dkb dkbVar = this.h;
                dkbVar.getClass();
                try {
                    dkbVar.M(c, (jye) dkbVar.b);
                } catch (Throwable th) {
                    wtd.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    wtd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    wtd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, pwd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    wtd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new nfa(this, (byte) 2);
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
                                wtd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    wtd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    wtd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    wtd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, pwd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(bj0Var, 0);
    }

    public kvd(aje ajeVar, Context context, bj0 bj0Var, bk bkVar) {
        super(ajeVar, context, bj0Var, bkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
