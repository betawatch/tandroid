// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fra implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ fra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        sl2 sl2Var;
        boolean z = false;
        dv5 dv5Var = null;
        amf amfVar = null;
        switch (this.a) {
            case 0:
                int i = cv5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof dv5)) {
                        bv5 bv5Var = new bv5();
                        bv5Var.a = iBinder;
                        dv5Var = bv5Var;
                    } else {
                        dv5Var = (dv5) queryLocalInterface;
                    }
                }
                sl2 sl2Var2 = new sl2(dv5Var, componentName, z, (byte) 18);
                if (((e31) ((WeakReference) this.b).get()) != null) {
                    g31.b = sl2Var2;
                    if (kq7.w1(mfe.w0).Y2() && (sl2Var = g31.b) != null) {
                        try {
                            ((bv5) ((dv5) sl2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                hbf hbfVar = (hbf) this.b;
                hbfVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                hbfVar.a().post(new fbf(this, iBinder));
                break;
            default:
                vsf.g("BillingClientTesting", "Billing Override Service connected.");
                juf jufVar = (juf) this.b;
                int i2 = mlf.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    amfVar = queryLocalInterface2 instanceof amf ? (amf) queryLocalInterface2 : new elf(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                jufVar.E = amfVar;
                jufVar.D = (byte) 2;
                int i3 = xuf.a;
                ztg c = xuf.c(26, xvg.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                l8b l8bVar = jufVar.h;
                l8bVar.getClass();
                try {
                    l8bVar.R(c, (fxg) l8bVar.b);
                    break;
                } catch (Throwable th) {
                    vsf.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((e31) ((WeakReference) this.b).get()) != null) {
                    g31.b = null;
                    break;
                }
                break;
            case 1:
                hbf hbfVar = (hbf) this.b;
                hbfVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                hbfVar.a().post(new gbf(this, b));
                break;
            default:
                vsf.h("BillingClientTesting", "Billing Override Service disconnected.");
                juf jufVar = (juf) this.b;
                jufVar.E = null;
                jufVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ fra() {
        this.a = (byte) 0;
    }
}
