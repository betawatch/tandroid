// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ped implements v35, w35 {
    public final no a;
    public final boolean b;
    public zcd c;

    public ped(no noVar, boolean z) {
        this.a = noVar;
        this.b = z;
    }

    @Override // v35
    public final void onConnected(Bundle bundle) {
        u2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // w35
    public final void onConnectionFailed(su2 su2Var) {
        no noVar = this.a;
        boolean z = this.b;
        u2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        zcd zcdVar = this.c;
        zcdVar.a.lock();
        try {
            zcdVar.m.x1(su2Var, noVar, z);
        } finally {
            zcdVar.a.unlock();
        }
    }

    @Override // v35
    public final void onConnectionSuspended(int i) {
        u2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
