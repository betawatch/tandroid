// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bqe extends cwd {
    public final IBinder g;
    public final /* synthetic */ dj0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bqe(dj0 dj0Var, int i, IBinder iBinder, Bundle bundle) {
        super(dj0Var, i, bundle);
        this.h = dj0Var;
        this.g = iBinder;
    }

    @Override // cwd
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            rjf.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            dj0 dj0Var = this.h;
            String l = dj0Var.l();
            mkd mkdVar = dj0Var.t;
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
            if (mkdVar == null) {
                return true;
            }
            ((bc5) mkdVar.b).onConnected(g);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // cwd
    public final void b(tx2 tx2Var) {
        dj0 dj0Var = this.h;
        ef9 ef9Var = dj0Var.u;
        if (ef9Var != null) {
            ((cc5) ef9Var.b).onConnectionFailed(tx2Var);
        }
        dj0Var.s(tx2Var);
    }
}
