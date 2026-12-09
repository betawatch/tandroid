// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qce extends kid {
    public final IBinder g;
    public final /* synthetic */ qh0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qce(qh0 qh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(qh0Var, i, bundle);
        this.h = qh0Var;
        this.g = iBinder;
    }

    @Override // kid
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            o5f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            qh0 qh0Var = this.h;
            String l = qh0Var.l();
            wl8 wl8Var = qh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = qh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = qh0Var.b(iBinder);
            if (b == null || !(qh0Var.y(2, 4, b) || qh0Var.y(3, 4, b))) {
                return false;
            }
            qh0Var.z = null;
            Bundle g = qh0Var.g();
            if (wl8Var == null) {
                return true;
            }
            ((n55) wl8Var.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // kid
    public final void b(bv2 bv2Var) {
        qh0 qh0Var = this.h;
        n19 n19Var = qh0Var.u;
        if (n19Var != null) {
            ((o55) n19Var.b).onConnectionFailed(bv2Var);
        }
        qh0Var.s(bv2Var);
    }
}
