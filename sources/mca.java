// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mca implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ mca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vz6 vz6Var;
        boolean z = false;
        el5 el5Var = null;
        hjd hjdVar = null;
        switch (this.a) {
            case 0:
                int i = dl5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof el5)) {
                        cl5 cl5Var = new cl5();
                        cl5Var.a = iBinder;
                        el5Var = cl5Var;
                    } else {
                        el5Var = (el5) queryLocalInterface;
                    }
                }
                vz6 vz6Var2 = new vz6(el5Var, componentName, z, (byte) 17);
                if (((l01) ((WeakReference) this.b).get()) != null) {
                    n01.b = vz6Var2;
                    if (ef7.s1(wec.t0).U2() && (vz6Var = n01.b) != null) {
                        try {
                            ((cl5) ((el5) vz6Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                n8d n8dVar = (n8d) this.b;
                n8dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                n8dVar.a().post(new l8d(this, iBinder));
                break;
            default:
                dqd.g("BillingClientTesting", "Billing Override Service connected.");
                rrd rrdVar = (rrd) this.b;
                int i2 = tid.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    hjdVar = queryLocalInterface2 instanceof hjd ? (hjd) queryLocalInterface2 : new lid(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                rrdVar.E = hjdVar;
                rrdVar.D = (byte) 2;
                int i3 = esd.a;
                lre c = esd.c(26, kte.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ylc ylcVar = rrdVar.h;
                ylcVar.getClass();
                try {
                    ylcVar.s(c, (sue) ylcVar.b);
                    break;
                } catch (Throwable th) {
                    dqd.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((l01) ((WeakReference) this.b).get()) != null) {
                    n01.b = null;
                    break;
                }
                break;
            case 1:
                n8d n8dVar = (n8d) this.b;
                n8dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                n8dVar.a().post(new m8d(this, b));
                break;
            default:
                dqd.h("BillingClientTesting", "Billing Override Service disconnected.");
                rrd rrdVar = (rrd) this.b;
                rrdVar.E = null;
                rrdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ mca() {
        this.a = (byte) 0;
    }
}
