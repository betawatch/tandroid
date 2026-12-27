// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tdf implements xb5, yb5 {
    public final zp a;
    public final boolean b;
    public ccf c;

    public tdf(zp zpVar, boolean z) {
        this.a = zpVar;
        this.b = z;
    }

    @Override // xb5
    public final void onConnected(Bundle bundle) {
        t2h.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // yb5
    public final void onConnectionFailed(mx2 mx2Var) {
        zp zpVar = this.a;
        boolean z = this.b;
        t2h.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        ccf ccfVar = this.c;
        ccfVar.a.lock();
        try {
            ccfVar.m.A(mx2Var, zpVar, z);
        } finally {
            ccfVar.a.unlock();
        }
    }

    @Override // xb5
    public final void onConnectionSuspended(int i) {
        t2h.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
