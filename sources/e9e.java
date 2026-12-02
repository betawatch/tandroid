// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class e9e extends xed {
    public final IBinder g;
    public final /* synthetic */ sg0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9e(sg0 sg0Var, int i, IBinder iBinder, Bundle bundle) {
        super(sg0Var, i, bundle);
        this.h = sg0Var;
        this.g = iBinder;
    }

    @Override // xed
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            x1f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            sg0 sg0Var = this.h;
            String l = sg0Var.l();
            bc9 bc9Var = sg0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = sg0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = sg0Var.b(iBinder);
            if (b == null || !(sg0Var.y(2, 4, b) || sg0Var.y(3, 4, b))) {
                return false;
            }
            sg0Var.z = null;
            Bundle g = sg0Var.g();
            if (bc9Var == null) {
                return true;
            }
            ((z25) bc9Var.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // xed
    public final void b(zt2 zt2Var) {
        sg0 sg0Var = this.h;
        ru8 ru8Var = sg0Var.u;
        if (ru8Var != null) {
            ((a35) ru8Var.b).onConnectionFailed(zt2Var);
        }
        sg0Var.s(zt2Var);
    }
}
