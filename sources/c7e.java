// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c7e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ rh0 b;

    public c7e(rh0 rh0Var, int i) {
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
            rh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof vid)) ? new vid(iBinder) : (vid) queryLocalInterface;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        tje tjeVar = new tje(rh0Var2, 0, null);
        hpd hpdVar = rh0Var2.k;
        hpdVar.sendMessage(hpdVar.obtainMessage(7, i, -1, tjeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        hpd hpdVar = rh0Var2.k;
        hpdVar.sendMessage(hpdVar.obtainMessage(6, i, 1));
    }
}
