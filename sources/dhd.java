// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dhd implements n55, o55 {
    public final zo a;
    public final boolean b;
    public nfd c;

    public dhd(zo zoVar, boolean z) {
        this.a = zoVar;
        this.b = z;
    }

    @Override // n55
    public final void onConnected(Bundle bundle) {
        o5f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // o55
    public final void onConnectionFailed(bv2 bv2Var) {
        zo zoVar = this.a;
        boolean z = this.b;
        o5f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        nfd nfdVar = this.c;
        nfdVar.a.lock();
        try {
            nfdVar.m.s1(bv2Var, zoVar, z);
        } finally {
            nfdVar.a.unlock();
        }
    }

    @Override // n55
    public final void onConnectionSuspended(int i) {
        o5f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
