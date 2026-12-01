// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qdd implements a35, b35 {
    public final yn a;
    public final boolean b;
    public acd c;

    public qdd(yn ynVar, boolean z) {
        this.a = ynVar;
        this.b = z;
    }

    @Override // a35
    public final void onConnected(Bundle bundle) {
        w1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // b35
    public final void onConnectionFailed(zt2 zt2Var) {
        yn ynVar = this.a;
        boolean z = this.b;
        w1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        acd acdVar = this.c;
        acdVar.a.lock();
        try {
            acdVar.m.A1(zt2Var, ynVar, z);
        } finally {
            acdVar.a.unlock();
        }
    }

    @Override // a35
    public final void onConnectionSuspended(int i) {
        w1f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
