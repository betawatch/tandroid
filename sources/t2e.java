// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t2e implements ServiceConnection {
    public final int a;
    public final /* synthetic */ hg0 b;

    public t2e(hg0 hg0Var, int i) {
        this.b = hg0Var;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        hg0 hg0Var = this.b;
        if (iBinder == null) {
            hg0Var.z();
            return;
        }
        synchronized (hg0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            hg0Var.n = (queryLocalInterface == null || !(queryLocalInterface instanceof ned)) ? new ned(iBinder) : (ned) queryLocalInterface;
        }
        hg0 hg0Var2 = this.b;
        int i = this.a;
        lfe lfeVar = new lfe(hg0Var2, 0, null);
        xkd xkdVar = hg0Var2.k;
        xkdVar.sendMessage(xkdVar.obtainMessage(7, i, -1, lfeVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        hg0 hg0Var = this.b;
        synchronized (hg0Var.m) {
            hg0Var.n = null;
        }
        hg0 hg0Var2 = this.b;
        int i = this.a;
        xkd xkdVar = hg0Var2.k;
        xkdVar.sendMessage(xkdVar.obtainMessage(6, i, 1));
    }
}
