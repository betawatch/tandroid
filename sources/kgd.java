// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kgd implements j45, k45 {
    public final so a;
    public final boolean b;
    public ued c;

    public kgd(so soVar, boolean z) {
        this.a = soVar;
        this.b = z;
    }

    @Override // j45
    public final void onConnected(Bundle bundle) {
        r4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // k45
    public final void onConnectionFailed(wu2 wu2Var) {
        so soVar = this.a;
        boolean z = this.b;
        r4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        ued uedVar = this.c;
        uedVar.a.lock();
        try {
            uedVar.m.q1(wu2Var, soVar, z);
        } finally {
            uedVar.a.unlock();
        }
    }

    @Override // j45
    public final void onConnectionSuspended(int i) {
        r4f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
