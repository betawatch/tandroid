// default package

import android.os.Bundle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lmd implements q65, r65 {
    public final ap a;
    public final boolean b;
    public vkd c;

    public lmd(ap apVar, boolean z) {
        this.a = apVar;
        this.b = z;
    }

    @Override // q65
    public final void onConnected(Bundle bundle) {
        raf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // r65
    public final void onConnectionFailed(kv2 kv2Var) {
        ap apVar = this.a;
        boolean z = this.b;
        raf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        vkd vkdVar = this.c;
        vkdVar.a.lock();
        try {
            vkdVar.m.q(kv2Var, apVar, z);
        } finally {
            vkdVar.a.unlock();
        }
    }

    @Override // q65
    public final void onConnectionSuspended(int i) {
        raf.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
