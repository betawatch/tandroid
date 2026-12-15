// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cjd implements i65, j65 {
    public final ap a;
    public final boolean b;
    public lhd c;

    public cjd(ap apVar, boolean z) {
        this.a = apVar;
        this.b = z;
    }

    @Override // i65
    public final void onConnected(Bundle bundle) {
        n7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // j65
    public final void onConnectionFailed(mv2 mv2Var) {
        ap apVar = this.a;
        boolean z = this.b;
        n7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        lhd lhdVar = this.c;
        lhdVar.a.lock();
        try {
            lhdVar.m.h1(mv2Var, apVar, z);
        } finally {
            lhdVar.a.unlock();
        }
    }

    @Override // i65
    public final void onConnectionSuspended(int i) {
        n7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
