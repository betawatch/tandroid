// default package

import android.os.Bundle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fgd implements d45, e45 {
    public final no a;
    public final boolean b;
    public oed c;

    public fgd(no noVar, boolean z) {
        this.a = noVar;
        this.b = z;
    }

    @Override // d45
    public final void onConnected(Bundle bundle) {
        n4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // e45
    public final void onConnectionFailed(su2 su2Var) {
        no noVar = this.a;
        boolean z = this.b;
        n4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        oed oedVar = this.c;
        oedVar.a.lock();
        try {
            oedVar.m.y1(su2Var, noVar, z);
        } finally {
            oedVar.a.unlock();
        }
    }

    @Override // d45
    public final void onConnectionSuspended(int i) {
        n4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
