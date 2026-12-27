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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class juf extends nk0 {
    public final Context C;
    public volatile byte D;
    public volatile amf E;
    public volatile fra F;
    public volatile ScheduledExecutorService G;

    public juf(ju7 ju7Var, Context context, ml mlVar) {
        super(ju7Var, context, mlVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final wyf D(int i) {
        if (!I()) {
            vsf.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, pvf.a(-1, "Billing Override Service connection is disconnected."));
            return new lyf(0);
        }
        lrf lrfVar = new lrf();
        lrfVar.b = this;
        lrfVar.a = i;
        ajh ajhVar = new ajh();
        ajhVar.c = new yrh();
        aqh aqhVar = new aqh(ajhVar);
        ajhVar.b = aqhVar;
        ajhVar.a = lrf.class;
        try {
            lrfVar.a(ajhVar);
            ajhVar.a = "billingOverrideService.getBillingOverride";
            return aqhVar;
        } catch (Exception e) {
            vhg vhgVar = new vhg(e);
            vdh vdhVar = sgh.f;
            moh mohVar = aqhVar.b;
            if (vdhVar.d(mohVar, null, vhgVar)) {
                sgh.d(mohVar);
            }
            return aqhVar;
        }
    }

    public final void E(int i, int i2, yk0 yk0Var) {
        int i3 = xuf.a;
        zsg b = xuf.b(i, i2, yk0Var, null, xvg.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.I(b);
    }

    public final void F(int i, gy2 gy2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        wyf D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            p0g p0gVar = new p0g();
            p0gVar.n = D;
            mof mofVar = new mof();
            mofVar.b = p0gVar;
            p0gVar.r = scheduledExecutorService.schedule(mofVar, 28500L, timeUnit);
            D.c(mofVar, zwf.a);
            D = p0gVar;
        }
        je8 je8Var = new je8(this, i, gy2Var, runnable);
        D.c(new sxf((Object) D, (Object) je8Var, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // nk0
    public final void a(dy2 dy2Var, ey2 ey2Var) {
        F(4, new qw4(dy2Var, ey2Var), new q12(this, dy2Var, ey2Var, false, (byte) 7));
    }

    @Override // nk0
    public final yk0 b(Activity activity, xk0 xk0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(e38.m1, 28, pvf.p);
            vsf.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, pvf.p);
            vsf.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            yk0 a = pvf.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, xk0Var);
        } catch (Exception e3) {
            yk0 yk0Var = pvf.f;
            E(e38.n1, 2, yk0Var);
            vsf.i("BillingClientTesting", "An internal error occurred.", e3);
            return yk0Var;
        }
    }

    @Override // nk0
    public final void c(zl8 zl8Var, tg0 tg0Var) {
        F(7, new qw4((Object) tg0Var, (byte) 2), new q12(this, zl8Var, tg0Var, false, (byte) 6));
    }

    @Override // nk0
    public final void d(vk0 vk0Var) {
        synchronized (this) {
            if (I()) {
                vsf.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = xuf.a;
                ztg c = xuf.c(26, xvg.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                l8b l8bVar = this.h;
                l8bVar.getClass();
                try {
                    l8bVar.R(c, (fxg) l8bVar.b);
                } catch (Throwable th) {
                    vsf.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    vsf.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    vsf.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, pvf.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    vsf.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new fra(this, (byte) 2);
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
                                vsf.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    vsf.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    vsf.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    vsf.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, pvf.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(vk0Var);
    }

    public juf(ju7 ju7Var, Context context, vk0 vk0Var, ml mlVar) {
        super(ju7Var, context, vk0Var, mlVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
