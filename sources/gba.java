// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gba implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ gba(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        uy6 uy6Var;
        boolean z = false;
        ak5 ak5Var = null;
        phd phdVar = null;
        switch (this.a) {
            case 0:
                int i = zj5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof ak5)) {
                        yj5 yj5Var = new yj5();
                        yj5Var.a = iBinder;
                        ak5Var = yj5Var;
                    } else {
                        ak5Var = (ak5) queryLocalInterface;
                    }
                }
                uy6 uy6Var2 = new uy6(ak5Var, componentName, z, (byte) 17);
                if (((l01) ((WeakReference) this.b).get()) != null) {
                    n01.b = uy6Var2;
                    if (ce7.s1(pdc.t0).U2() && (uy6Var = n01.b) != null) {
                        try {
                            ((yj5) ((ak5) uy6Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                v6d v6dVar = (v6d) this.b;
                v6dVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                v6dVar.a().post(new t6d(this, iBinder));
                break;
            default:
                lod.g("BillingClientTesting", "Billing Override Service connected.");
                zpd zpdVar = (zpd) this.b;
                int i2 = bhd.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    phdVar = queryLocalInterface2 instanceof phd ? (phd) queryLocalInterface2 : new tgd(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                zpdVar.E = phdVar;
                zpdVar.D = (byte) 2;
                int i3 = mqd.a;
                tpe c = mqd.c(26, rre.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                qkc qkcVar = zpdVar.h;
                qkcVar.getClass();
                try {
                    qkcVar.r(c, (zse) qkcVar.b);
                    break;
                } catch (Throwable th) {
                    lod.i("BillingLogger", "Unable to log.", th);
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
                v6d v6dVar = (v6d) this.b;
                v6dVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                v6dVar.a().post(new u6d(this, b));
                break;
            default:
                lod.h("BillingClientTesting", "Billing Override Service disconnected.");
                zpd zpdVar = (zpd) this.b;
                zpdVar.E = null;
                zpdVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ gba() {
        this.a = (byte) 0;
    }
}
