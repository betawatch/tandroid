// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qed implements u35, v35 {
    public final mo a;
    public final boolean b;
    public add c;

    public qed(mo moVar, boolean z) {
        this.a = moVar;
        this.b = z;
    }

    @Override // u35
    public final void onConnected(Bundle bundle) {
        v2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // v35
    public final void onConnectionFailed(ru2 ru2Var) {
        mo moVar = this.a;
        boolean z = this.b;
        v2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        add addVar = this.c;
        addVar.a.lock();
        try {
            addVar.m.x1(ru2Var, moVar, z);
        } finally {
            addVar.a.unlock();
        }
    }

    @Override // u35
    public final void onConnectionSuspended(int i) {
        v2f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
