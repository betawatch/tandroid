// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tud implements bc5, cc5 {
    public final bq a;
    public final boolean b;
    public ctd c;

    public tud(bq bqVar, boolean z) {
        this.a = bqVar;
        this.b = z;
    }

    @Override // bc5
    public final void onConnected(Bundle bundle) {
        rjf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // cc5
    public final void onConnectionFailed(tx2 tx2Var) {
        bq bqVar = this.a;
        boolean z = this.b;
        rjf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        ctd ctdVar = this.c;
        ctdVar.a.lock();
        try {
            ctdVar.m.V(tx2Var, bqVar, z);
        } finally {
            ctdVar.a.unlock();
        }
    }

    @Override // bc5
    public final void onConnectionSuspended(int i) {
        rjf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
