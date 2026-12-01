// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rdd implements z25, a35 {
    public final yn a;
    public final boolean b;
    public bcd c;

    public rdd(yn ynVar, boolean z) {
        this.a = ynVar;
        this.b = z;
    }

    @Override // z25
    public final void onConnected(Bundle bundle) {
        x1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // a35
    public final void onConnectionFailed(zt2 zt2Var) {
        yn ynVar = this.a;
        boolean z = this.b;
        x1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        bcd bcdVar = this.c;
        bcdVar.a.lock();
        try {
            bcdVar.m.A1(zt2Var, ynVar, z);
        } finally {
            bcdVar.a.unlock();
        }
    }

    @Override // z25
    public final void onConnectionSuspended(int i) {
        x1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
