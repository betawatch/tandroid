// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gqa implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ gqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        rl2 rl2Var;
        boolean z = false;
        bv5 bv5Var = null;
        lkf lkfVar = null;
        switch (this.a) {
            case 0:
                int i = av5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof bv5)) {
                        zu5 zu5Var = new zu5();
                        zu5Var.a = iBinder;
                        bv5Var = zu5Var;
                    } else {
                        bv5Var = (bv5) queryLocalInterface;
                    }
                }
                rl2 rl2Var2 = new rl2(bv5Var, componentName, z, (byte) 18);
                if (((d31) ((WeakReference) this.b).get()) != null) {
                    f31.b = rl2Var2;
                    if (wp7.w1(aee.w0).Y2() && (rl2Var = f31.b) != null) {
                        try {
                            ((zu5) ((bv5) rl2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                s9f s9fVar = (s9f) this.b;
                s9fVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                s9fVar.a().post(new q9f(this, iBinder));
                break;
            default:
                grf.g("BillingClientTesting", "Billing Override Service connected.");
                usf usfVar = (usf) this.b;
                int i2 = xjf.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    lkfVar = queryLocalInterface2 instanceof lkf ? (lkf) queryLocalInterface2 : new pjf(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                usfVar.E = lkfVar;
                usfVar.D = (byte) 2;
                int i3 = itf.a;
                ksg c = itf.c(26, iug.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                m7b m7bVar = usfVar.h;
                m7bVar.getClass();
                try {
                    m7bVar.R(c, (qvg) m7bVar.b);
                    break;
                } catch (Throwable th) {
                    grf.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((d31) ((WeakReference) this.b).get()) != null) {
                    f31.b = null;
                    break;
                }
                break;
            case 1:
                s9f s9fVar = (s9f) this.b;
                s9fVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                s9fVar.a().post(new r9f(this, b));
                break;
            default:
                grf.h("BillingClientTesting", "Billing Override Service disconnected.");
                usf usfVar = (usf) this.b;
                usfVar.E = null;
                usfVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ gqa() {
        this.a = (byte) 0;
    }
}
