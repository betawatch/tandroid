// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class l6e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ gh0 b;

    public l6e(gh0 gh0Var, int i) {
        this.b = gh0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        gh0 gh0Var = this.b;
        if (iBinder == null) {
            gh0Var.z();
            return;
        }
        synchronized (gh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            gh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof eid)) ? new eid(iBinder) : (eid) queryLocalInterface;
        }
        gh0 gh0Var2 = this.b;
        int i = this.a;
        cje cjeVar = new cje(gh0Var2, 0, null);
        qod qodVar = gh0Var2.k;
        qodVar.sendMessage(qodVar.obtainMessage(7, i, -1, cjeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        gh0 gh0Var = this.b;
        synchronized (gh0Var.m) {
            gh0Var.n = null;
        }
        gh0 gh0Var2 = this.b;
        int i = this.a;
        qod qodVar = gh0Var2.k;
        qodVar.sendMessage(qodVar.obtainMessage(6, i, 1));
    }
}
