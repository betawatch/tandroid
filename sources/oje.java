// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oje implements ServiceConnection {
    public final int a;
    public final /* synthetic */ di0 b;

    public oje(di0 di0Var, int i) {
        this.b = di0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        di0 di0Var = this.b;
        if (iBinder == null) {
            di0Var.z();
            return;
        }
        synchronized (di0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            di0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof pvd)) ? new pvd(iBinder) : (pvd) queryLocalInterface;
        }
        di0 di0Var2 = this.b;
        int i = this.a;
        gwe gweVar = new gwe(di0Var2, 0, null);
        u1e u1eVar = di0Var2.k;
        u1eVar.sendMessage(u1eVar.obtainMessage(7, i, -1, gweVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        di0 di0Var = this.b;
        synchronized (di0Var.m) {
            di0Var.n = null;
        }
        di0 di0Var2 = this.b;
        int i = this.a;
        u1e u1eVar = di0Var2.k;
        u1eVar.sendMessage(u1eVar.obtainMessage(6, i, 1));
    }
}
