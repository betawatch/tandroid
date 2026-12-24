// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qce implements ServiceConnection {
    public final int a;
    public final /* synthetic */ rh0 b;

    public qce(rh0 rh0Var, int i) {
        this.b = rh0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        rh0 rh0Var = this.b;
        if (iBinder == null) {
            rh0Var.z();
            return;
        }
        synchronized (rh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            rh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof kod)) ? new kod(iBinder) : (kod) queryLocalInterface;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        ipe ipeVar = new ipe(rh0Var2, 0, null);
        vud vudVar = rh0Var2.k;
        vudVar.sendMessage(vudVar.obtainMessage(7, i, -1, ipeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        vud vudVar = rh0Var2.k;
        vudVar.sendMessage(vudVar.obtainMessage(6, i, 1));
    }
}
