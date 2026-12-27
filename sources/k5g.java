// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k5g implements ServiceConnection {
    public final int a;
    public final /* synthetic */ aj0 b;

    public k5g(aj0 aj0Var, int i) {
        this.b = aj0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        aj0 aj0Var = this.b;
        if (iBinder == null) {
            aj0Var.z();
            return;
        }
        synchronized (aj0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            aj0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof khf)) ? new khf(iBinder) : (khf) queryLocalInterface;
        }
        aj0 aj0Var2 = this.b;
        int i = this.a;
        aig aigVar = new aig(aj0Var2, 0, null);
        pnf pnfVar = aj0Var2.k;
        pnfVar.sendMessage(pnfVar.obtainMessage(7, i, -1, aigVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        aj0 aj0Var = this.b;
        synchronized (aj0Var.m) {
            aj0Var.n = null;
        }
        aj0 aj0Var2 = this.b;
        int i = this.a;
        pnf pnfVar = aj0Var2.k;
        pnfVar.sendMessage(pnfVar.obtainMessage(6, i, 1));
    }
}
