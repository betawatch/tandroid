// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rvg implements ServiceConnection {
    public final int a;
    public final /* synthetic */ hi0 b;

    public rvg(hi0 hi0Var, int i) {
        this.b = hi0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        hi0 hi0Var = this.b;
        if (iBinder == null) {
            hi0Var.z();
            return;
        }
        synchronized (hi0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            hi0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof q7g)) ? new q7g(iBinder) : (q7g) queryLocalInterface;
        }
        hi0 hi0Var2 = this.b;
        int i = this.a;
        i8h i8hVar = new i8h(hi0Var2, 0, null);
        xdg xdgVar = hi0Var2.k;
        xdgVar.sendMessage(xdgVar.obtainMessage(7, i, -1, i8hVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        hi0 hi0Var = this.b;
        synchronized (hi0Var.m) {
            hi0Var.n = null;
        }
        hi0 hi0Var2 = this.b;
        int i = this.a;
        xdg xdgVar = hi0Var2.k;
        xdgVar.sendMessage(xdgVar.obtainMessage(6, i, 1));
    }
}
