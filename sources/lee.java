// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lee extends fkd {
    public final IBinder g;
    public final /* synthetic */ rh0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lee(rh0 rh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(rh0Var, i, bundle);
        this.h = rh0Var;
        this.g = iBinder;
    }

    @Override // fkd
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            j7f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            rh0 rh0Var = this.h;
            String l = rh0Var.l();
            r89 r89Var = rh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = rh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = rh0Var.b(iBinder);
            if (b == null || !(rh0Var.y(2, 4, b) || rh0Var.y(3, 4, b))) {
                return false;
            }
            rh0Var.z = null;
            Bundle g = rh0Var.g();
            if (r89Var == null) {
                return true;
            }
            ((f65) r89Var.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // fkd
    public final void b(mv2 mv2Var) {
        rh0 rh0Var = this.h;
        iv8 iv8Var = rh0Var.u;
        if (iv8Var != null) {
            ((g65) iv8Var.b).onConnectionFailed(mv2Var);
        }
        rh0Var.s(mv2Var);
    }
}
