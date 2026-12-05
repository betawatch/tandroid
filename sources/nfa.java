// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class nfa implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ nfa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        aj2 aj2Var;
        en5 en5Var = null;
        and andVar = null;
        switch (this.a) {
            case 0:
                int i = dn5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof en5)) {
                        cn5 cn5Var = new cn5();
                        cn5Var.a = iBinder;
                        en5Var = cn5Var;
                    } else {
                        en5Var = (en5) queryLocalInterface;
                    }
                }
                aj2 aj2Var2 = new aj2((Object) en5Var, (Object) componentName, (byte) 19);
                if (((j11) ((WeakReference) this.b).get()) != null) {
                    l11.b = aj2Var2;
                    if (kh7.s1(nic.t0).U2() && (aj2Var = l11.b) != null) {
                        try {
                            ((cn5) ((en5) aj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                ecd ecdVar = (ecd) this.b;
                ecdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                ecdVar.a().post(new ccd(this, iBinder));
                break;
            default:
                wtd.g("BillingClientTesting", "Billing Override Service connected.");
                kvd kvdVar = (kvd) this.b;
                int i2 = mmd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    andVar = queryLocalInterface2 instanceof and ? (and) queryLocalInterface2 : new emd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                kvdVar.E = andVar;
                kvdVar.D = (byte) 2;
                int i3 = xvd.a;
                cve c = xvd.c(26, bxe.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                dkb dkbVar = kvdVar.h;
                dkbVar.getClass();
                try {
                    dkbVar.M(c, (jye) dkbVar.b);
                    break;
                } catch (Throwable th) {
                    wtd.i("BillingLogger", "Unable to log.", th);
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
                ecd ecdVar = (ecd) this.b;
                ecdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                ecdVar.a().post(new dcd(this, b));
                break;
            default:
                wtd.h("BillingClientTesting", "Billing Override Service disconnected.");
                kvd kvdVar = (kvd) this.b;
                kvdVar.E = null;
                kvdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ nfa() {
        this.a = (byte) 0;
    }
}
