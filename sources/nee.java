// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class nee extends hkd {
    public final IBinder g;
    public final /* synthetic */ rh0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nee(rh0 rh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(rh0Var, i, bundle);
        this.h = rh0Var;
        this.g = iBinder;
    }

    @Override // hkd
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            l7f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            rh0 rh0Var = this.h;
            String l = rh0Var.l();
            s89 s89Var = rh0Var.t;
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
            if (s89Var == null) {
                return true;
            }
            ((g65) s89Var.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // hkd
    public final void b(mv2 mv2Var) {
        rh0 rh0Var = this.h;
        jv8 jv8Var = rh0Var.u;
        if (jv8Var != null) {
            ((h65) jv8Var.b).onConnectionFailed(mv2Var);
        }
        rh0Var.s(mv2Var);
    }
}
