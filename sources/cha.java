// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cha implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ cha(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        v37 v37Var;
        op5 op5Var = null;
        icg icgVar = null;
        switch (this.a) {
            case 0:
                int i = np5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof op5)) {
                        mp5 mp5Var = new mp5();
                        mp5Var.a = iBinder;
                        op5Var = mp5Var;
                    } else {
                        op5Var = (op5) queryLocalInterface;
                    }
                }
                v37 v37Var2 = new v37(op5Var, componentName, (byte) 20);
                if (((c21) ((WeakReference) this.b).get()) != null) {
                    e21.b = v37Var2;
                    if (gj7.w1(b6f.w0).Y2() && (v37Var = e21.b) != null) {
                        try {
                            ((mp5) ((op5) v37Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                r1g r1gVar = (r1g) this.b;
                r1gVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                r1gVar.a().post(new p1g(this, iBinder));
                break;
            default:
                djg.g("BillingClientTesting", "Billing Override Service connected.");
                rkg rkgVar = (rkg) this.b;
                int i2 = ubg.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    icgVar = queryLocalInterface2 instanceof icg ? (icg) queryLocalInterface2 : new mbg(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                rkgVar.E = icgVar;
                rkgVar.D = (byte) 2;
                int i3 = elg.a;
                gkh c = elg.c(26, emh.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                cj9 cj9Var = rkgVar.h;
                cj9Var.getClass();
                try {
                    cj9Var.F1(c, (mnh) cj9Var.b);
                    break;
                } catch (Throwable th) {
                    djg.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((c21) ((WeakReference) this.b).get()) != null) {
                    e21.b = null;
                    break;
                }
                break;
            case 1:
                r1g r1gVar = (r1g) this.b;
                r1gVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                r1gVar.a().post(new q1g(this, b));
                break;
            default:
                djg.h("BillingClientTesting", "Billing Override Service disconnected.");
                rkg rkgVar = (rkg) this.b;
                rkgVar.E = null;
                rkgVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ cha() {
        this.a = (byte) 0;
    }
}
