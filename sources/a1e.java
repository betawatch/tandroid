// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a1e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ hg0 b;

    public a1e(hg0 hg0Var, int i) {
        this.b = hg0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        hg0 hg0Var = this.b;
        if (iBinder == null) {
            hg0Var.z();
            return;
        }
        synchronized (hg0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            hg0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof vcd)) ? new vcd(iBinder) : (vcd) queryLocalInterface;
        }
        hg0 hg0Var2 = this.b;
        int i = this.a;
        sde sdeVar = new sde(hg0Var2, 0, null);
        fjd fjdVar = hg0Var2.k;
        fjdVar.sendMessage(fjdVar.obtainMessage(7, i, -1, sdeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        hg0 hg0Var = this.b;
        synchronized (hg0Var.m) {
            hg0Var.n = null;
        }
        hg0 hg0Var2 = this.b;
        int i = this.a;
        fjd fjdVar = hg0Var2.k;
        fjdVar.sendMessage(fjdVar.obtainMessage(6, i, 1));
    }
}
