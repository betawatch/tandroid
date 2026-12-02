// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
