// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c9g extends cff {
    public final IBinder g;
    public final /* synthetic */ aj0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9g(aj0 aj0Var, int i, IBinder iBinder, Bundle bundle) {
        super(aj0Var, i, bundle);
        this.h = aj0Var;
        this.g = iBinder;
    }

    @Override // cff
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            t2h.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            aj0 aj0Var = this.h;
            String l = aj0Var.l();
            h8a h8aVar = aj0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = aj0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = aj0Var.b(iBinder);
            if (b == null || !(aj0Var.y(2, 4, b) || aj0Var.y(3, 4, b))) {
                return false;
            }
            aj0Var.z = null;
            Bundle g = aj0Var.g();
            if (h8aVar == null) {
                return true;
            }
            ((xb5) h8aVar.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // cff
    public final void b(mx2 mx2Var) {
        aj0 aj0Var = this.h;
        hde hdeVar = aj0Var.u;
        if (hdeVar != null) {
            ((yb5) hdeVar.b).onConnectionFailed(mx2Var);
        }
        aj0Var.s(mx2Var);
    }
}
