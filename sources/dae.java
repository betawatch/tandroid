// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dae extends xfd {
    public final IBinder g;
    public final /* synthetic */ fh0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dae(fh0 fh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(fh0Var, i, bundle);
        this.h = fh0Var;
        this.g = iBinder;
    }

    @Override // xfd
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            v2f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            fh0 fh0Var = this.h;
            String l = fh0Var.l();
            gw8 gw8Var = fh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = fh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = fh0Var.b(iBinder);
            if (b == null || !(fh0Var.y(2, 4, b) || fh0Var.y(3, 4, b))) {
                return false;
            }
            fh0Var.z = null;
            Bundle g = fh0Var.g();
            if (gw8Var == null) {
                return true;
            }
            ((u35) gw8Var.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // xfd
    public final void b(ru2 ru2Var) {
        fh0 fh0Var = this.h;
        v59 v59Var = fh0Var.u;
        if (v59Var != null) {
            ((v35) v59Var.b).onConnectionFailed(ru2Var);
        }
        fh0Var.s(ru2Var);
    }
}
