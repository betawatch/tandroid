// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class chg implements c55, d55 {
    public final op a;
    public final boolean b;
    public lfg c;

    public chg(op opVar, boolean z) {
        this.a = opVar;
        this.b = z;
    }

    @Override // c55
    public final void onConnected(Bundle bundle) {
        z6i.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // d55
    public final void onConnectionFailed(gt2 gt2Var) {
        op opVar = this.a;
        boolean z = this.b;
        z6i.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        lfg lfgVar = this.c;
        lfgVar.a.lock();
        try {
            lfgVar.m.A0(gt2Var, opVar, z);
        } finally {
            lfgVar.a.unlock();
        }
    }

    @Override // c55
    public final void onConnectionSuspended(int i) {
        z6i.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
