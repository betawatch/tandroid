// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nqa implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ nqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zl2 zl2Var;
        boolean z = false;
        iv5 iv5Var = null;
        k1e k1eVar = null;
        switch (this.a) {
            case 0:
                int i = hv5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof iv5)) {
                        gv5 gv5Var = new gv5();
                        gv5Var.a = iBinder;
                        iv5Var = gv5Var;
                    } else {
                        iv5Var = (iv5) queryLocalInterface;
                    }
                }
                zl2 zl2Var2 = new zl2(iv5Var, componentName, z, (byte) 18);
                if (((i31) ((WeakReference) this.b).get()) != null) {
                    k31.b = zl2Var2;
                    if (cq7.w1(yuc.w0).Y2() && (zl2Var = k31.b) != null) {
                        try {
                            ((gv5) ((iv5) zl2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                sqd sqdVar = (sqd) this.b;
                sqdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                sqdVar.a().post(new qqd(this, iBinder));
                break;
            default:
                f8e.g("BillingClientTesting", "Billing Override Service connected.");
                t9e t9eVar = (t9e) this.b;
                int i2 = w0e.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    k1eVar = queryLocalInterface2 instanceof k1e ? (k1e) queryLocalInterface2 : new o0e(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                t9eVar.E = k1eVar;
                t9eVar.D = (byte) 2;
                int i3 = hae.a;
                k9f c = hae.c(26, ibf.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                t7b t7bVar = t9eVar.h;
                t7bVar.getClass();
                try {
                    t7bVar.R(c, (qcf) t7bVar.b);
                    break;
                } catch (Throwable th) {
                    f8e.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((i31) ((WeakReference) this.b).get()) != null) {
                    k31.b = null;
                    break;
                }
                break;
            case 1:
                sqd sqdVar = (sqd) this.b;
                sqdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                sqdVar.a().post(new rqd(this, b));
                break;
            default:
                f8e.h("BillingClientTesting", "Billing Override Service disconnected.");
                t9e t9eVar = (t9e) this.b;
                t9eVar.E = null;
                t9eVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ nqa() {
        this.a = (byte) 0;
    }
}
