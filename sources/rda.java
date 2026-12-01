// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rda implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ rda(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ni2 ni2Var;
        bm5 bm5Var = null;
        lkd lkdVar = null;
        switch (this.a) {
            case 0:
                int i = am5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof bm5)) {
                        zl5 zl5Var = new zl5();
                        zl5Var.a = iBinder;
                        bm5Var = zl5Var;
                    } else {
                        bm5Var = (bm5) queryLocalInterface;
                    }
                }
                ni2 ni2Var2 = new ni2((Object) bm5Var, (Object) componentName, (byte) 19);
                if (((w01) ((WeakReference) this.b).get()) != null) {
                    y01.b = ni2Var2;
                    if (fg7.s1(dgc.t0).U2() && (ni2Var = y01.b) != null) {
                        try {
                            ((zl5) ((bm5) ni2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                r9d r9dVar = (r9d) this.b;
                r9dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                r9dVar.a().post(new p9d(this, iBinder));
                break;
            default:
                hrd.g("BillingClientTesting", "Billing Override Service connected.");
                wsd wsdVar = (wsd) this.b;
                int i2 = xjd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    lkdVar = queryLocalInterface2 instanceof lkd ? (lkd) queryLocalInterface2 : new pjd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                wsdVar.E = lkdVar;
                wsdVar.D = (byte) 2;
                int i3 = jtd.a;
                ose c = jtd.c(26, nue.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qob qobVar = wsdVar.h;
                qobVar.getClass();
                try {
                    qobVar.V(c, (vve) qobVar.b);
                    break;
                } catch (Throwable th) {
                    hrd.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((w01) ((WeakReference) this.b).get()) != null) {
                    y01.b = null;
                    break;
                }
                break;
            case 1:
                r9d r9dVar = (r9d) this.b;
                r9dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                r9dVar.a().post(new q9d(this, b));
                break;
            default:
                hrd.h("BillingClientTesting", "Billing Override Service disconnected.");
                wsd wsdVar = (wsd) this.b;
                wsdVar.E = null;
                wsdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ rda() {
        this.a = (byte) 0;
    }
}
