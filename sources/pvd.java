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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pvd extends yi0 {
    public final Context C;
    public volatile byte D;
    public volatile fnd E;
    public volatile yfa F;
    public volatile ScheduledExecutorService G;

    public pvd(fje fjeVar, Context context, hk hkVar) {
        super(fjeVar, context, hkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b0e E(int i) {
        if (!J()) {
            bud.h("BillingClientTesting", "Billing Override Service is not ready.");
            F(94, 28, uwd.a(-1, "Billing Override Service connection is disconnected."));
            return new qzd(0);
        }
        ij0 ij0Var = new ij0();
        ij0Var.b = this;
        ij0Var.a = i;
        kkf kkfVar = new kkf();
        kkfVar.c = new htf();
        krf krfVar = new krf(kkfVar);
        kkfVar.b = krfVar;
        kkfVar.a = ij0Var.getClass();
        try {
            kkfVar.a = ij0Var.a(kkfVar);
        } catch (Exception e) {
            cje cjeVar = new cje(e);
            pef pefVar = bif.f;
            wpf wpfVar = krfVar.b;
            if (pefVar.d(wpfVar, null, cjeVar)) {
                bif.d(wpfVar);
            }
        }
        return krfVar;
    }

    public final void F(int i, int i2, kj0 kj0Var) {
        int i3 = cwd.a;
        hue b = cwd.b(i, i2, kj0Var, null, fxe.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.z(b);
    }

    public final void G(int i, pv2 pv2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        b0e E = E(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!E.isDone()) {
            w1e w1eVar = new w1e();
            w1eVar.n = E;
            f1e f1eVar = new f1e();
            f1eVar.b = w1eVar;
            w1eVar.r = scheduledExecutorService.schedule(f1eVar, 28500L, timeUnit);
            E.c(f1eVar, eyd.a);
            E = w1eVar;
        }
        h48 h48Var = new h48(this, i, pv2Var, runnable);
        E.c(new xyd(E, h48Var, (byte) 0), e());
    }

    public final synchronized boolean J() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // yi0
    public final void a(mv2 mv2Var, nv2 nv2Var) {
        G(4, new cr4(mv2Var, nv2Var), new b02(this, mv2Var, nv2Var, false, (byte) 7));
    }

    @Override // yi0
    public final kj0 b(Activity activity, jj0 jj0Var) {
        int i = 0;
        try {
            i = ((Integer) E(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            F(yt7.m1, 28, uwd.p);
            bud.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            F(95, 28, uwd.p);
            bud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            kj0 a = uwd.a(i, "Billing override value was set by a license tester.");
            F(93, 2, a);
            D(a);
            return a;
        }
        try {
            return super.b(activity, jj0Var);
        } catch (Exception e3) {
            kj0 kj0Var = uwd.f;
            F(yt7.n1, 2, kj0Var);
            bud.i("BillingClientTesting", "An internal error occurred.", e3);
            return kj0Var;
        }
    }

    @Override // yi0
    public final void c(xu4 xu4Var, wh0 wh0Var) {
        G(7, new cr4((Object) wh0Var, (byte) 2), new b02(this, xu4Var, wh0Var, false, (byte) 6));
    }

    @Override // yi0
    public final void d(gj0 gj0Var) {
        synchronized (this) {
            if (J()) {
                bud.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = cwd.a;
                hve c = cwd.c(26, fxe.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                bec becVar = this.h;
                becVar.getClass();
                try {
                    becVar.H(c, (nye) becVar.b);
                } catch (Throwable th) {
                    bud.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    bud.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    bud.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    F(38, 26, uwd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    bud.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new yfa(this, (byte) 2);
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
                                bud.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    bud.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    bud.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    bud.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    F(i2, 26, uwd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(gj0Var, 0);
    }

    public pvd(fje fjeVar, Context context, gj0 gj0Var, hk hkVar) {
        super(fjeVar, context, gj0Var, hkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
