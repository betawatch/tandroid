// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mba implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ mba(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        si2 si2Var;
        vk5 vk5Var = null;
        bid bidVar = null;
        switch (this.a) {
            case 0:
                int i = uk5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof vk5)) {
                        tk5 tk5Var = new tk5();
                        tk5Var.a = iBinder;
                        vk5Var = tk5Var;
                    } else {
                        vk5Var = (vk5) queryLocalInterface;
                    }
                }
                si2 si2Var2 = new si2((Object) vk5Var, (Object) componentName, (byte) 19);
                if (((k11) ((WeakReference) this.b).get()) != null) {
                    m11.b = si2Var2;
                    if (ye7.t1(aec.t0).V2() && (si2Var = m11.b) != null) {
                        try {
                            ((tk5) ((vk5) si2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                h7d h7dVar = (h7d) this.b;
                h7dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                h7dVar.a().post(new f7d(this, iBinder));
                break;
            default:
                xod.g("BillingClientTesting", "Billing Override Service connected.");
                lqd lqdVar = (lqd) this.b;
                int i2 = nhd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    bidVar = queryLocalInterface2 instanceof bid ? (bid) queryLocalInterface2 : new fhd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                lqdVar.E = bidVar;
                lqdVar.D = (byte) 2;
                int i3 = yqd.a;
                fqe c = yqd.c(26, dse.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                nmb nmbVar = lqdVar.h;
                nmbVar.getClass();
                try {
                    nmbVar.I(c, (lte) nmbVar.b);
                    break;
                } catch (Throwable th) {
                    xod.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((k11) ((WeakReference) this.b).get()) != null) {
                    m11.b = null;
                    break;
                }
                break;
            case 1:
                h7d h7dVar = (h7d) this.b;
                h7dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                h7dVar.a().post(new g7d(this, b));
                break;
            default:
                xod.h("BillingClientTesting", "Billing Override Service disconnected.");
                lqd lqdVar = (lqd) this.b;
                lqdVar.E = null;
                lqdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ mba() {
        this.a = (byte) 0;
    }
}
