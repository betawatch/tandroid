// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cwd implements ec5, fc5 {
    public final bq a;
    public final boolean b;
    public lud c;

    public cwd(bq bqVar, boolean z) {
        this.a = bqVar;
        this.b = z;
    }

    @Override // ec5
    public final void onConnected(Bundle bundle) {
        zkf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // fc5
    public final void onConnectionFailed(vx2 vx2Var) {
        bq bqVar = this.a;
        boolean z = this.b;
        zkf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        lud ludVar = this.c;
        ludVar.a.lock();
        try {
            ludVar.m.V(vx2Var, bqVar, z);
        } finally {
            ludVar.a.unlock();
        }
    }

    @Override // ec5
    public final void onConnectionSuspended(int i) {
        zkf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
