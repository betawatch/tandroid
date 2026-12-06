// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class q6e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ kh0 b;

    public q6e(kh0 kh0Var, int i) {
        this.b = kh0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        kh0 kh0Var = this.b;
        if (iBinder == null) {
            kh0Var.z();
            return;
        }
        synchronized (kh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            kh0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof kid)) ? new kid(iBinder) : (kid) queryLocalInterface;
        }
        kh0 kh0Var2 = this.b;
        int i = this.a;
        ije ijeVar = new ije(kh0Var2, 0, null);
        vod vodVar = kh0Var2.k;
        vodVar.sendMessage(vodVar.obtainMessage(7, i, -1, ijeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        kh0 kh0Var = this.b;
        synchronized (kh0Var.m) {
            kh0Var.n = null;
        }
        kh0 kh0Var2 = this.b;
        int i = this.a;
        vod vodVar = kh0Var2.k;
        vodVar.sendMessage(vodVar.obtainMessage(6, i, 1));
    }
}
