// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iff implements yb5, zb5 {
    public final zp a;
    public final boolean b;
    public rdf c;

    public iff(zp zpVar, boolean z) {
        this.a = zpVar;
        this.b = z;
    }

    @Override // yb5
    public final void onConnected(Bundle bundle) {
        g4h.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // zb5
    public final void onConnectionFailed(nx2 nx2Var) {
        zp zpVar = this.a;
        boolean z = this.b;
        g4h.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        rdf rdfVar = this.c;
        rdfVar.a.lock();
        try {
            rdfVar.m.A(nx2Var, zpVar, z);
        } finally {
            rdfVar.a.unlock();
        }
    }

    @Override // yb5
    public final void onConnectionSuspended(int i) {
        g4h.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
