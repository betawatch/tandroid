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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rkg extends uj0 {
    public final Context C;
    public volatile byte D;
    public volatile icg E;
    public volatile cha F;
    public volatile ScheduledExecutorService G;

    public rkg(k4i k4iVar, Context context, zk zkVar) {
        super(k4iVar, context, zkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final dpg D(int i) {
        if (!I()) {
            djg.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, wlg.a(-1, "Billing Override Service connection is disconnected."));
            return new tog(0);
        }
        thg thgVar = new thg();
        thgVar.b = this;
        thgVar.a = i;
        i9i i9iVar = new i9i();
        i9iVar.c = new fii();
        igi igiVar = new igi(i9iVar);
        i9iVar.b = igiVar;
        i9iVar.a = thg.class;
        try {
            thgVar.a(i9iVar);
            i9iVar.a = "billingOverrideService.getBillingOverride";
            return igiVar;
        } catch (Exception e) {
            d8h d8hVar = new d8h(e);
            q4i q4iVar = a7i.f;
            uei ueiVar = igiVar.b;
            if (q4iVar.d(ueiVar, null, d8hVar)) {
                a7i.d(ueiVar);
            }
            return igiVar;
        }
    }

    public final void E(int i, int i2, fk0 fk0Var) {
        int i3 = elg.a;
        gjh b = elg.b(i, i2, fk0Var, null, emh.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.X0(b);
    }

    public final void F(int i, ov2 ov2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        dpg D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            wqg wqgVar = new wqg();
            wqgVar.n = D;
            u5g u5gVar = new u5g();
            u5gVar.b = wqgVar;
            wqgVar.r = scheduledExecutorService.schedule(u5gVar, 28500L, timeUnit);
            D.c(u5gVar, gng.a);
            D = wqgVar;
        }
        p68 p68Var = new p68(this, i, ov2Var, runnable);
        D.c(new zng((Object) D, (Object) p68Var, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // uj0
    public final void a(lv2 lv2Var, mv2 mv2Var) {
        F(4, new rs4(lv2Var, mv2Var), new vz1(this, lv2Var, mv2Var, false, (byte) 7));
    }

    @Override // uj0
    public final fk0 b(Activity activity, ek0 ek0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(yv7.m1, 28, wlg.p);
            djg.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, wlg.p);
            djg.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            fk0 a = wlg.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, ek0Var);
        } catch (Exception e3) {
            fk0 fk0Var = wlg.f;
            E(yv7.n1, 2, fk0Var);
            djg.i("BillingClientTesting", "An internal error occurred.", e3);
            return fk0Var;
        }
    }

    @Override // uj0
    public final void c(q19 q19Var, ag0 ag0Var) {
        F(7, new rs4((Object) ag0Var, (byte) 2), new vz1(this, q19Var, ag0Var, false, (byte) 6));
    }

    @Override // uj0
    public final void d(ck0 ck0Var) {
        synchronized (this) {
            if (I()) {
                djg.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = elg.a;
                gkh c = elg.c(26, emh.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                cj9 cj9Var = this.h;
                cj9Var.getClass();
                try {
                    cj9Var.F1(c, (mnh) cj9Var.b);
                } catch (Throwable th) {
                    djg.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    djg.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    djg.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, wlg.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    djg.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new cha(this, (byte) 2);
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
                                djg.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    djg.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    djg.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    djg.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, wlg.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(ck0Var);
    }

    public rkg(k4i k4iVar, Context context, ck0 ck0Var, zk zkVar) {
        super(k4iVar, context, ck0Var, zkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
