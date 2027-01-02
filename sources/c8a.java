// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c8a implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ c8a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        xy6 xy6Var;
        mk5 mk5Var = null;
        mng mngVar = null;
        switch (this.a) {
            case 0:
                int i = lk5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof mk5)) {
                        kk5 kk5Var = new kk5();
                        kk5Var.a = iBinder;
                        mk5Var = kk5Var;
                    } else {
                        mk5Var = (mk5) queryLocalInterface;
                    }
                }
                xy6 xy6Var2 = new xy6(mk5Var, componentName, (byte) 23);
                if (((n11) ((WeakReference) this.b).get()) != null) {
                    i4h.b = xy6Var2;
                    if (rd7.w1(yhf.w0).W2() && (xy6Var = i4h.b) != null) {
                        try {
                            ((kk5) ((mk5) xy6Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            xc4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                xcg xcgVar = (xcg) this.b;
                xcgVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                xcgVar.a().post(new vcg(this, iBinder));
                break;
            default:
                fug.g("BillingClientTesting", "Billing Override Service connected.");
                tvg tvgVar = (tvg) this.b;
                int i2 = ymg.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    mngVar = queryLocalInterface2 instanceof mng ? (mng) queryLocalInterface2 : new qmg(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                tvgVar.E = mngVar;
                tvgVar.D = (byte) 2;
                int i3 = gwg.a;
                hvh c = gwg.c(26, fxh.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ubg ubgVar = tvgVar.h;
                ubgVar.getClass();
                try {
                    ubgVar.q(c, (nyh) ubgVar.b);
                    break;
                } catch (Throwable th) {
                    fug.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((n11) ((WeakReference) this.b).get()) != null) {
                    i4h.b = null;
                    break;
                }
                break;
            case 1:
                xcg xcgVar = (xcg) this.b;
                xcgVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                xcgVar.a().post(new wcg(this, b));
                break;
            default:
                fug.h("BillingClientTesting", "Billing Override Service disconnected.");
                tvg tvgVar = (tvg) this.b;
                tvgVar.E = null;
                tvgVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ c8a() {
        this.a = (byte) 0;
    }
}
