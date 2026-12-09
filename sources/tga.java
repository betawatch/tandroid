// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tga implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ tga(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jj2 jj2Var;
        oo5 oo5Var = null;
        ynd yndVar = null;
        switch (this.a) {
            case 0:
                int i = no5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof oo5)) {
                        mo5 mo5Var = new mo5();
                        mo5Var.a = iBinder;
                        oo5Var = mo5Var;
                    } else {
                        oo5Var = (oo5) queryLocalInterface;
                    }
                }
                jj2 jj2Var2 = new jj2((Object) oo5Var, (Object) componentName, (byte) 18);
                if (((t11) ((WeakReference) this.b).get()) != null) {
                    v11.b = jj2Var2;
                    if (xi7.s1(njc.t0).U2() && (jj2Var = v11.b) != null) {
                        try {
                            ((mo5) ((oo5) jj2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                ddd dddVar = (ddd) this.b;
                dddVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                dddVar.a().post(new bdd(this, iBinder));
                break;
            default:
                tud.g("BillingClientTesting", "Billing Override Service connected.");
                iwd iwdVar = (iwd) this.b;
                int i2 = knd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    yndVar = queryLocalInterface2 instanceof ynd ? (ynd) queryLocalInterface2 : new cnd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                iwdVar.E = yndVar;
                iwdVar.D = (byte) 2;
                int i3 = vwd.a;
                awe c = vwd.c(26, yxe.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                vec vecVar = iwdVar.h;
                vecVar.getClass();
                try {
                    vecVar.I(c, (hze) vecVar.b);
                    break;
                } catch (Throwable th) {
                    tud.i("BillingLogger", "Unable to log.", th);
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
                ddd dddVar = (ddd) this.b;
                dddVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                dddVar.a().post(new cdd(this, b));
                break;
            default:
                tud.h("BillingClientTesting", "Billing Override Service disconnected.");
                iwd iwdVar = (iwd) this.b;
                iwdVar.E = null;
                iwdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ tga() {
        this.a = (byte) 0;
    }
}
