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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class usf extends nk0 {
    public final Context C;
    public volatile byte D;
    public volatile lkf E;
    public volatile gqa F;
    public volatile ScheduledExecutorService G;

    public usf(vt7 vt7Var, Context context, ml mlVar) {
        super(vt7Var, context, mlVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final hxf D(int i) {
        if (!I()) {
            grf.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, auf.a(-1, "Billing Override Service connection is disconnected."));
            return new xwf(0);
        }
        wpf wpfVar = new wpf();
        wpfVar.b = this;
        wpfVar.a = i;
        lhh lhhVar = new lhh();
        lhhVar.c = new jqh();
        loh lohVar = new loh(lhhVar);
        lhhVar.b = lohVar;
        lhhVar.a = wpf.class;
        try {
            wpfVar.a(lhhVar);
            lhhVar.a = "billingOverrideService.getBillingOverride";
            return lohVar;
        } catch (Exception e) {
            ggg gggVar = new ggg(e);
            hch hchVar = dfh.f;
            xmh xmhVar = lohVar.b;
            if (hchVar.d(xmhVar, null, gggVar)) {
                dfh.d(xmhVar);
            }
            return lohVar;
        }
    }

    public final void E(int i, int i2, yk0 yk0Var) {
        int i3 = itf.a;
        krg b = itf.b(i, i2, yk0Var, null, iug.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.I(b);
    }

    public final void F(int i, fy2 fy2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        hxf D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            azf azfVar = new azf();
            azfVar.n = D;
            xmf xmfVar = new xmf();
            xmfVar.b = azfVar;
            azfVar.r = scheduledExecutorService.schedule(xmfVar, 28500L, timeUnit);
            D.c(xmfVar, kvf.a);
            D = azfVar;
        }
        jd8 jd8Var = new jd8(this, i, fy2Var, runnable);
        D.c(new dwf((Object) D, (Object) jd8Var, (byte) 0), e());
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
    public final void a(cy2 cy2Var, dy2 dy2Var) {
        F(4, new pw4(cy2Var, dy2Var), new p12(this, cy2Var, dy2Var, false, (byte) 7));
    }

    @Override // nk0
    public final yk0 b(Activity activity, xk0 xk0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(q28.m1, 28, auf.p);
            grf.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, auf.p);
            grf.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            yk0 a = auf.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, xk0Var);
        } catch (Exception e3) {
            yk0 yk0Var = auf.f;
            E(q28.n1, 2, yk0Var);
            grf.i("BillingClientTesting", "An internal error occurred.", e3);
            return yk0Var;
        }
    }

    @Override // nk0
    public final void c(zk8 zk8Var, tg0 tg0Var) {
        F(7, new pw4((Object) tg0Var, (byte) 2), new p12(this, zk8Var, tg0Var, false, (byte) 6));
    }

    @Override // nk0
    public final void d(vk0 vk0Var) {
        synchronized (this) {
            if (I()) {
                grf.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = itf.a;
                ksg c = itf.c(26, iug.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                m7b m7bVar = this.h;
                m7bVar.getClass();
                try {
                    m7bVar.R(c, (qvg) m7bVar.b);
                } catch (Throwable th) {
                    grf.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    grf.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    grf.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, auf.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    grf.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new gqa(this, (byte) 2);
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
                                grf.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    grf.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    grf.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    grf.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, auf.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(vk0Var);
    }

    public usf(vt7 vt7Var, Context context, vk0 vk0Var, ml mlVar) {
        super(vt7Var, context, vk0Var, mlVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
