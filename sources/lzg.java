// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class lzg implements ServiceConnection {
    public final int a;
    public final /* synthetic */ hi0 b;

    public lzg(hi0 hi0Var, int i) {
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
            hi0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof kbg)) ? new kbg(iBinder) : (kbg) queryLocalInterface;
        }
        hi0 hi0Var2 = this.b;
        int i = this.a;
        cch cchVar = new cch(hi0Var2, 0, null);
        rhg rhgVar = hi0Var2.k;
        rhgVar.sendMessage(rhgVar.obtainMessage(7, i, -1, cchVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        hi0 hi0Var = this.b;
        synchronized (hi0Var.m) {
            hi0Var.n = null;
        }
        hi0 hi0Var2 = this.b;
        int i = this.a;
        rhg rhgVar = hi0Var2.k;
        rhgVar.sendMessage(rhgVar.obtainMessage(6, i, 1));
    }
}
