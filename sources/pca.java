// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import j$.util.Objects;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pca implements ServiceConnection {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ pca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        uh2 uh2Var;
        boolean z = false;
        km5 km5Var = null;
        rng rngVar = null;
        switch (this.a) {
            case 0:
                int i = jm5.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof km5)) {
                        im5 im5Var = new im5();
                        im5Var.a = iBinder;
                        km5Var = im5Var;
                    } else {
                        km5Var = (km5) queryLocalInterface;
                    }
                }
                uh2 uh2Var2 = new uh2(km5Var, componentName, z, (byte) 23);
                if (((s11) ((WeakReference) this.b).get()) != null) {
                    j4h.b = uh2Var2;
                    if (gg7.w1(zhf.w0).W2() && (uh2Var = j4h.b) != null) {
                        try {
                            ((im5) ((km5) uh2Var.b)).b();
                            break;
                        } catch (RemoteException unused) {
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 1:
                bdg bdgVar = (bdg) this.b;
                bdgVar.b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                bdgVar.a().post(new zcg(this, iBinder));
                break;
            default:
                mug.g("BillingClientTesting", "Billing Override Service connected.");
                awg awgVar = (awg) this.b;
                int i2 = dng.b;
                if (iBinder != null) {
                    IInterface queryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    rngVar = queryLocalInterface2 instanceof rng ? (rng) queryLocalInterface2 : new vmg(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 10);
                }
                awgVar.E = rngVar;
                awgVar.D = (byte) 2;
                int i3 = nwg.a;
                ovh c = nwg.c(26, mxh.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                rpg rpgVar = awgVar.h;
                rpgVar.getClass();
                try {
                    rpgVar.j(c, (uyh) rpgVar.b);
                    break;
                } catch (Throwable th) {
                    mug.i("BillingLogger", "Unable to log.", th);
                }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = 0;
        switch (this.a) {
            case 0:
                if (((s11) ((WeakReference) this.b).get()) != null) {
                    j4h.b = null;
                    break;
                }
                break;
            case 1:
                bdg bdgVar = (bdg) this.b;
                bdgVar.b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                bdgVar.a().post(new adg(this, b));
                break;
            default:
                mug.h("BillingClientTesting", "Billing Override Service disconnected.");
                awg awgVar = (awg) this.b;
                awgVar.E = null;
                awgVar.D = (byte) 0;
                break;
        }
    }

    public /* synthetic */ pca() {
        this.a = (byte) 0;
    }
}
