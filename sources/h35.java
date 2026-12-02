// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class h35 implements z25 {
    public final /* synthetic */ nm5 a;

    public h35(nm5 nm5Var) {
        this.a = nm5Var;
    }

    @Override // z25
    public final void onConnected(Bundle bundle) {
        og6 og6Var = (og6) this.a;
        og6Var.M = true;
        try {
            ((un3) a.i()).checkLocationSettings(og6Var.O, new hg6(og6Var, (byte) 1));
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override // z25
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
