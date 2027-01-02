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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tvg extends nj0 {
    public final Context C;
    public volatile byte D;
    public volatile mng E;
    public volatile c8a F;
    public volatile ScheduledExecutorService G;

    public tvg(qii qiiVar, Context context, bl blVar) {
        super(qiiVar, context, blVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e0h D(int i) {
        if (!I()) {
            fug.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, xwg.a(-1, "Billing Override Service connection is disconnected."));
            return new uzg(0);
        }
        vsg vsgVar = new vsg();
        vsgVar.b = this;
        vsgVar.a = i;
        iki ikiVar = new iki();
        ikiVar.c = new dti();
        gri griVar = new gri(ikiVar);
        ikiVar.b = griVar;
        ikiVar.a = vsg.class;
        try {
            vsgVar.a(ikiVar);
            ikiVar.a = "billingOverrideService.getBillingOverride";
            return griVar;
        } catch (Exception e) {
            ejh ejhVar = new ejh(e);
            eki ekiVar = aii.f;
            spi spiVar = griVar.b;
            if (ekiVar.d(spiVar, null, ejhVar)) {
                aii.d(spiVar);
            }
            return griVar;
        }
    }

    public final void E(int i, int i2, yj0 yj0Var) {
        int i3 = gwg.a;
        huh b = gwg.b(i, i2, yj0Var, null, fxh.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.h(b);
    }

    public final void F(int i, dt2 dt2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        e0h D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            y1h y1hVar = new y1h();
            y1hVar.n = D;
            g9g g9gVar = new g9g();
            g9gVar.b = y1hVar;
            y1hVar.r = scheduledExecutorService.schedule(g9gVar, 28500L, timeUnit);
            D.c(g9gVar, hyg.a);
            D = y1hVar;
        }
        h18 h18Var = new h18(this, i, dt2Var, runnable);
        D.c(new azg((Object) D, (Object) h18Var, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // nj0
    public final void a(at2 at2Var, bt2 bt2Var) {
        F(4, new ko4(at2Var, bt2Var), new gy1(this, at2Var, bt2Var, false, (byte) 7));
    }

    @Override // nj0
    public final yj0 b(Activity activity, xj0 xj0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(jq7.m1, 28, xwg.p);
            fug.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, xwg.p);
            fug.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            yj0 a = xwg.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, xj0Var);
        } catch (Exception e3) {
            yj0 yj0Var = xwg.f;
            E(jq7.n1, 2, yj0Var);
            fug.i("BillingClientTesting", "An internal error occurred.", e3);
            return yj0Var;
        }
    }

    @Override // nj0
    public final void c(vm7 vm7Var, tf0 tf0Var) {
        F(7, new ko4((Object) tf0Var, (byte) 2), new gy1(this, vm7Var, tf0Var, false, (byte) 6));
    }

    @Override // nj0
    public final void d(vj0 vj0Var) {
        synchronized (this) {
            if (I()) {
                fug.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = gwg.a;
                hvh c = gwg.c(26, fxh.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ubg ubgVar = this.h;
                ubgVar.getClass();
                try {
                    ubgVar.q(c, (nyh) ubgVar.b);
                } catch (Throwable th) {
                    fug.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    fug.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    fug.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, xwg.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    fug.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new c8a(this, (byte) 2);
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
                                fug.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    fug.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    fug.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    fug.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, xwg.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(vj0Var);
    }

    public tvg(qii qiiVar, Context context, vj0 vj0Var, bl blVar) {
        super(qiiVar, context, vj0Var, blVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
