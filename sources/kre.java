// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kre extends lxd {
    public final IBinder g;
    public final /* synthetic */ dj0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kre(dj0 dj0Var, int i, IBinder iBinder, Bundle bundle) {
        super(dj0Var, i, bundle);
        this.h = dj0Var;
        this.g = iBinder;
    }

    @Override // lxd
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            zkf.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            dj0 dj0Var = this.h;
            String l = dj0Var.l();
            vld vldVar = dj0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = dj0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = dj0Var.b(iBinder);
            if (b == null || !(dj0Var.y(2, 4, b) || dj0Var.y(3, 4, b))) {
                return false;
            }
            dj0Var.z = null;
            Bundle g = dj0Var.g();
            if (vldVar == null) {
                return true;
            }
            ((ec5) vldVar.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // lxd
    public final void b(vx2 vx2Var) {
        dj0 dj0Var = this.h;
        eg9 eg9Var = dj0Var.u;
        if (eg9Var != null) {
            ((fc5) eg9Var.b).onConnectionFailed(vx2Var);
        }
        dj0Var.s(vx2Var);
    }
}
