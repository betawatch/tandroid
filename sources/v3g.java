// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v3g implements ServiceConnection {
    public final int a;
    public final /* synthetic */ aj0 b;

    public v3g(aj0 aj0Var, int i) {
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
            aj0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof vff)) ? new vff(iBinder) : (vff) queryLocalInterface;
        }
        aj0 aj0Var2 = this.b;
        int i = this.a;
        lgg lggVar = new lgg(aj0Var2, 0, null);
        amf amfVar = aj0Var2.k;
        amfVar.sendMessage(amfVar.obtainMessage(7, i, -1, lggVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        aj0 aj0Var = this.b;
        synchronized (aj0Var.m) {
            aj0Var.n = null;
        }
        aj0 aj0Var2 = this.b;
        int i = this.a;
        amf amfVar = aj0Var2.k;
        amfVar.sendMessage(amfVar.obtainMessage(6, i, 1));
    }
}
