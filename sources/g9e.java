// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class g9e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ rh0 b;

    public g9e(rh0 rh0Var, int i) {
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
            rh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof ald)) ? new ald(iBinder) : (ald) queryLocalInterface;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        yle yleVar = new yle(rh0Var2, 0, null);
        lrd lrdVar = rh0Var2.k;
        lrdVar.sendMessage(lrdVar.obtainMessage(7, i, -1, yleVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        lrd lrdVar = rh0Var2.k;
        lrdVar.sendMessage(lrdVar.obtainMessage(6, i, 1));
    }
}
