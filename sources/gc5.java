// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gc5 implements yb5 {
    public final /* synthetic */ pv5 a;

    public gc5(pv5 pv5Var) {
        this.a = pv5Var;
    }

    @Override // yb5
    public final void onConnected(Bundle bundle) {
        lq6 lq6Var = (lq6) this.a;
        lq6Var.P = true;
        try {
            ((t63) a.i()).checkLocationSettings(lq6Var.R, new eq6(lq6Var, (byte) 1));
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override // yb5
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
