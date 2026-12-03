// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gea implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ gea(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bj2 bj2Var;
        xm5 xm5Var = null;
        kld kldVar = null;
        switch (this.a) {
            case 0:
                int i = wm5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof xm5)) {
                        vm5 vm5Var = new vm5();
                        vm5Var.a = iBinder;
                        xm5Var = vm5Var;
                    } else {
                        xm5Var = (xm5) queryLocalInterface;
                    }
                }
                bj2 bj2Var2 = new bj2((Object) xm5Var, (Object) componentName, (byte) 19);
                if (((j11) ((WeakReference) this.b).get()) != null) {
                    l11.b = bj2Var2;
                    if (ah7.s1(ygc.t0).U2() && (bj2Var = l11.b) != null) {
                        try {
                            ((vm5) ((xm5) bj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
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
                qib qibVar = utdVar.h;
                qibVar.getClass();
                try {
                    qibVar.J(c, (swe) qibVar.b);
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
                if (((j11) ((WeakReference) this.b).get()) != null) {
                    l11.b = null;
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

    public /* synthetic */ gea() {
        this.a = (byte) 0;
    }
}
