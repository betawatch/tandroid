// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tha implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ tha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vj2 vj2Var;
        ip5 ip5Var = null;
        jpd jpdVar = null;
        switch (this.a) {
            case 0:
                int i = hp5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof ip5)) {
                        gp5 gp5Var = new gp5();
                        gp5Var.a = iBinder;
                        ip5Var = gp5Var;
                    } else {
                        ip5Var = (ip5) queryLocalInterface;
                    }
                }
                vj2 vj2Var2 = new vj2((Object) ip5Var, (Object) componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = vj2Var2;
                    if (ij7.s1(wkc.t0).U2() && (vj2Var = v11.b) != null) {
                        try {
                            ((gp5) ((ip5) vj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                oed oedVar = (oed) this.b;
                oedVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                oedVar.a().post(new med(this, iBinder));
                break;
            default:
                ewd.g("BillingClientTesting", "Billing Override Service connected.");
                txd txdVar = (txd) this.b;
                int i2 = vod.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    jpdVar = queryLocalInterface2 instanceof jpd ? (jpd) queryLocalInterface2 : new nod(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                txdVar.E = jpdVar;
                txdVar.D = (byte) 2;
                int i3 = gyd.a;
                lxe c = gyd.c(26, jze.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                bza bzaVar = txdVar.h;
                bzaVar.getClass();
                try {
                    bzaVar.S(c, (r0f) bzaVar.b);
                    break;
                } catch (Throwable th) {
                    ewd.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = null;
                    break;
                }
                break;
            case 1:
                oed oedVar = (oed) this.b;
                oedVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                oedVar.a().post(new ned(this, b));
                break;
            default:
                ewd.h("BillingClientTesting", "Billing Override Service disconnected.");
                txd txdVar = (txd) this.b;
                txdVar.E = null;
                txdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ tha() {
        this.a = (byte) 0;
    }
}
