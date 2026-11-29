// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class n1e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ ih0 b;

    public n1e(ih0 ih0Var, int i) {
        this.b = ih0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ih0 ih0Var = this.b;
        if (iBinder == null) {
            ih0Var.z();
            return;
        }
        synchronized (ih0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            ih0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof hdd)) ? new hdd(iBinder) : (hdd) queryLocalInterface;
        }
        ih0 ih0Var2 = this.b;
        int i = this.a;
        fee feeVar = new fee(ih0Var2, 0, null);
        rjd rjdVar = ih0Var2.k;
        rjdVar.sendMessage(rjdVar.obtainMessage(7, i, -1, feeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ih0 ih0Var = this.b;
        synchronized (ih0Var.m) {
            ih0Var.n = null;
        }
        ih0 ih0Var2 = this.b;
        int i = this.a;
        rjd rjdVar = ih0Var2.k;
        rjdVar.sendMessage(rjdVar.obtainMessage(6, i, 1));
    }
}
