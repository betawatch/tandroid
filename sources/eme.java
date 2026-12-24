// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eme implements ServiceConnection {
    public final int a;
    public final /* synthetic */ dj0 b;

    public eme(dj0 dj0Var, int i) {
        this.b = dj0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        dj0 dj0Var = this.b;
        if (iBinder == null) {
            dj0Var.z();
            return;
        }
        synchronized (dj0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            dj0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof dyd)) ? new dyd(iBinder) : (dyd) queryLocalInterface;
        }
        dj0 dj0Var2 = this.b;
        int i = this.a;
        uye uyeVar = new uye(dj0Var2, 0, null);
        i4e i4eVar = dj0Var2.k;
        i4eVar.sendMessage(i4eVar.obtainMessage(7, i, -1, uyeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        dj0 dj0Var = this.b;
        synchronized (dj0Var.m) {
            dj0Var.n = null;
        }
        dj0 dj0Var2 = this.b;
        int i = this.a;
        i4e i4eVar = dj0Var2.k;
        i4eVar.sendMessage(i4eVar.obtainMessage(6, i, 1));
    }
}
