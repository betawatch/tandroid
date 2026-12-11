// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lga implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ lga(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jj2 jj2Var;
        no5 no5Var = null;
        rnd rndVar = null;
        switch (this.a) {
            case 0:
                int i = mo5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof no5)) {
                        lo5 lo5Var = new lo5();
                        lo5Var.a = iBinder;
                        no5Var = lo5Var;
                    } else {
                        no5Var = (no5) queryLocalInterface;
                    }
                }
                jj2 jj2Var2 = new jj2((Object) no5Var, (Object) componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = jj2Var2;
                    if (li7.s1(djc.t0).U2() && (jj2Var = v11.b) != null) {
                        try {
                            ((lo5) ((no5) jj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                wcd wcdVar = (wcd) this.b;
                wcdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                wcdVar.a().post(new ucd(this, iBinder));
                break;
            default:
                nud.g("BillingClientTesting", "Billing Override Service connected.");
                bwd bwdVar = (bwd) this.b;
                int i2 = dnd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    rndVar = queryLocalInterface2 instanceof rnd ? (rnd) queryLocalInterface2 : new vmd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                bwdVar.E = rndVar;
                bwdVar.D = (byte) 2;
                int i3 = owd.a;
                sve c = owd.c(26, qxe.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qec qecVar = bwdVar.h;
                qecVar.getClass();
                try {
                    qecVar.K(c, (yye) qecVar.b);
                    break;
                } catch (Throwable th) {
                    nud.i("BillingLogger", "Unable to log.", th);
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
                wcd wcdVar = (wcd) this.b;
                wcdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                wcdVar.a().post(new vcd(this, b));
                break;
            default:
                nud.h("BillingClientTesting", "Billing Override Service disconnected.");
                bwd bwdVar = (bwd) this.b;
                bwdVar.E = null;
                bwdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ lga() {
        this.a = (byte) 0;
    }
}
