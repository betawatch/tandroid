// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        aj2 aj2Var;
        wm5 wm5Var = null;
        lld lldVar = null;
        switch (this.a) {
            case 0:
                int i = vm5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof wm5)) {
                        um5 um5Var = new um5();
                        um5Var.a = iBinder;
                        wm5Var = um5Var;
                    } else {
                        wm5Var = (wm5) queryLocalInterface;
                    }
                }
                aj2 aj2Var2 = new aj2((Object) wm5Var, (Object) componentName, (byte) 19);
                if (((i11) ((WeakReference) this.b).get()) != null) {
                    k11.b = aj2Var2;
                    if (zg7.s1(ygc.t0).T2() && (aj2Var = k11.b) != null) {
                        try {
                            ((um5) ((wm5) aj2Var.b)).b();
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
                qad qadVar = (qad) this.b;
                qadVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                qadVar.a().post(new oad(this, iBinder));
                break;
            default:
                hsd.g("BillingClientTesting", "Billing Override Service connected.");
                vtd vtdVar = (vtd) this.b;
                int i2 = xkd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    lldVar = queryLocalInterface2 instanceof lld ? (lld) queryLocalInterface2 : new pkd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                vtdVar.E = lldVar;
                vtdVar.D = (byte) 2;
                int i3 = iud.a;
                nte c = iud.c(26, lve.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qib qibVar = vtdVar.h;
                qibVar.getClass();
                try {
                    qibVar.J(c, (twe) qibVar.b);
                    break;
                } catch (Throwable th) {
                    hsd.i("BillingLogger", "Unable to log.", th);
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
                qad qadVar = (qad) this.b;
                qadVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                qadVar.a().post(new pad(this, b));
                break;
            default:
                hsd.h("BillingClientTesting", "Billing Override Service disconnected.");
                vtd vtdVar = (vtd) this.b;
                vtdVar.E = null;
                vtdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ gea() {
        this.a = (byte) 0;
    }
}
