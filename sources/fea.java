// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fea implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ fea(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        aj2 aj2Var;
        vm5 vm5Var = null;
        kld kldVar = null;
        switch (this.a) {
            case 0:
                int i = um5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof vm5)) {
                        tm5 tm5Var = new tm5();
                        tm5Var.a = iBinder;
                        vm5Var = tm5Var;
                    } else {
                        vm5Var = (vm5) queryLocalInterface;
                    }
                }
                aj2 aj2Var2 = new aj2((Object) vm5Var, (Object) componentName, (byte) 19);
                if (((i11) ((WeakReference) this.b).get()) != null) {
                    k11.b = aj2Var2;
                    if (yg7.s1(xgc.t0).T2() && (aj2Var = k11.b) != null) {
                        try {
                            ((tm5) ((vm5) aj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                pad padVar = (pad) this.b;
                padVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                padVar.a().post(new nad(this, iBinder));
                break;
            default:
                gsd.g("BillingClientTesting", "Billing Override Service connected.");
                utd utdVar = (utd) this.b;
                int i2 = wkd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    kldVar = queryLocalInterface2 instanceof kld ? (kld) queryLocalInterface2 : new okd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                utdVar.E = kldVar;
                utdVar.D = (byte) 2;
                int i3 = hud.a;
                mte c = hud.c(26, kve.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                pib pibVar = utdVar.h;
                pibVar.getClass();
                try {
                    pibVar.J(c, (swe) pibVar.b);
                    break;
                } catch (Throwable th) {
                    gsd.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((i11) ((WeakReference) this.b).get()) != null) {
                    k11.b = null;
                    break;
                }
                break;
            case 1:
                pad padVar = (pad) this.b;
                padVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                padVar.a().post(new oad(this, b));
                break;
            default:
                gsd.h("BillingClientTesting", "Billing Override Service disconnected.");
                utd utdVar = (utd) this.b;
                utdVar.E = null;
                utdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ fea() {
        this.a = (byte) 0;
    }
}
