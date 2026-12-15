// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ajd implements g65, h65 {
    public final ap a;
    public final boolean b;
    public jhd c;

    public ajd(ap apVar, boolean z) {
        this.a = apVar;
        this.b = z;
    }

    @Override // g65
    public final void onConnected(Bundle bundle) {
        l7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // h65
    public final void onConnectionFailed(mv2 mv2Var) {
        ap apVar = this.a;
        boolean z = this.b;
        l7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        jhd jhdVar = this.c;
        jhdVar.a.lock();
        try {
            jhdVar.m.h1(mv2Var, apVar, z);
        } finally {
            jhdVar.a.unlock();
        }
    }

    @Override // g65
    public final void onConnectionSuspended(int i) {
        l7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
