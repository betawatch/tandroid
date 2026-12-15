// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class i9e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ rh0 b;

    public i9e(rh0 rh0Var, int i) {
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
            rh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof cld)) ? new cld(iBinder) : (cld) queryLocalInterface;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        ame ameVar = new ame(rh0Var2, 0, null);
        nrd nrdVar = rh0Var2.k;
        nrdVar.sendMessage(nrdVar.obtainMessage(7, i, -1, ameVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        nrd nrdVar = rh0Var2.k;
        nrdVar.sendMessage(nrdVar.obtainMessage(6, i, 1));
    }
}
