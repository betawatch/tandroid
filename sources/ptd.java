// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ptd implements wa5, xa5 {
    public final bp a;
    public final boolean b;
    public yrd c;

    public ptd(bp bpVar, boolean z) {
        this.a = bpVar;
        this.b = z;
    }

    @Override // wa5
    public final void onConnected(Bundle bundle) {
        mif.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // xa5
    public final void onConnectionFailed(sw2 sw2Var) {
        bp bpVar = this.a;
        boolean z = this.b;
        mif.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        yrd yrdVar = this.c;
        yrdVar.a.lock();
        try {
            yrdVar.m.B(sw2Var, bpVar, z);
        } finally {
            yrdVar.a.unlock();
        }
    }

    @Override // wa5
    public final void onConnectionSuspended(int i) {
        mif.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
