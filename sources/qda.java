// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qda implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ qda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ni2 ni2Var;
        cm5 cm5Var = null;
        kkd kkdVar = null;
        switch (this.a) {
            case 0:
                int i = bm5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof cm5)) {
                        am5 am5Var = new am5();
                        am5Var.a = iBinder;
                        cm5Var = am5Var;
                    } else {
                        cm5Var = (cm5) queryLocalInterface;
                    }
                }
                ni2 ni2Var2 = new ni2((Object) cm5Var, (Object) componentName, (byte) 19);
                if (((w01) ((WeakReference) this.b).get()) != null) {
                    y01.b = ni2Var2;
                    if (fg7.s1(bgc.t0).U2() && (ni2Var = y01.b) != null) {
                        try {
                            ((am5) ((cm5) ni2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ae4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                q9d q9dVar = (q9d) this.b;
                q9dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                q9dVar.a().post(new o9d(this, iBinder));
                break;
            default:
                grd.g("BillingClientTesting", "Billing Override Service connected.");
                vsd vsdVar = (vsd) this.b;
                int i2 = wjd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    kkdVar = queryLocalInterface2 instanceof kkd ? (kkd) queryLocalInterface2 : new ojd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                vsdVar.E = kkdVar;
                vsdVar.D = (byte) 2;
                int i3 = itd.a;
                nse c = itd.c(26, mue.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                pob pobVar = vsdVar.h;
                pobVar.getClass();
                try {
                    pobVar.V(c, (uve) pobVar.b);
                    break;
                } catch (Throwable th) {
                    grd.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((w01) ((WeakReference) this.b).get()) != null) {
                    y01.b = null;
                    break;
                }
                break;
            case 1:
                q9d q9dVar = (q9d) this.b;
                q9dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                q9dVar.a().post(new p9d(this, b));
                break;
            default:
                grd.h("BillingClientTesting", "Billing Override Service disconnected.");
                vsd vsdVar = (vsd) this.b;
                vsdVar.E = null;
                vsdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ qda() {
        this.a = (byte) 0;
    }
}
