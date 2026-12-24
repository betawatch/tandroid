// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nra implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ nra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bm2 bm2Var;
        boolean z = false;
        mv5 mv5Var = null;
        t2e t2eVar = null;
        switch (this.a) {
            case 0:
                int i = lv5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof mv5)) {
                        kv5 kv5Var = new kv5();
                        kv5Var.a = iBinder;
                        mv5Var = kv5Var;
                    } else {
                        mv5Var = (mv5) queryLocalInterface;
                    }
                }
                bm2 bm2Var2 = new bm2(mv5Var, componentName, z, (byte) 18);
                if (((k31) ((WeakReference) this.b).get()) != null) {
                    m31.b = bm2Var2;
                    if (pq7.v1(hwc.w0).X2() && (bm2Var = m31.b) != null) {
                        try {
                            ((kv5) ((mv5) bm2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                bsd bsdVar = (bsd) this.b;
                bsdVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                bsdVar.a().post(new zrd(this, iBinder));
                break;
            default:
                o9e.g("BillingClientTesting", "Billing Override Service connected.");
                cbe cbeVar = (cbe) this.b;
                int i2 = f2e.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    t2eVar = queryLocalInterface2 instanceof t2e ? (t2e) queryLocalInterface2 : new x1e(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                cbeVar.E = t2eVar;
                cbeVar.D = (byte) 2;
                int i3 = pbe.a;
                taf c = pbe.c(26, rcf.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                s8b s8bVar = cbeVar.h;
                s8bVar.getClass();
                try {
                    s8bVar.R(c, (zdf) s8bVar.b);
                    break;
                } catch (Throwable th) {
                    o9e.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((k31) ((WeakReference) this.b).get()) != null) {
                    m31.b = null;
                    break;
                }
                break;
            case 1:
                bsd bsdVar = (bsd) this.b;
                bsdVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                bsdVar.a().post(new asd(this, b));
                break;
            default:
                o9e.h("BillingClientTesting", "Billing Override Service disconnected.");
                cbe cbeVar = (cbe) this.b;
                cbeVar.E = null;
                cbeVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ nra() {
        this.a = (byte) 0;
    }
}
