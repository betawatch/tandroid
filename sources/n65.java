// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n65 implements f65 {
    public final /* synthetic */ wp5 a;

    public n65(wp5 wp5Var) {
        this.a = wp5Var;
    }

    @Override // f65
    public final void onConnected(Bundle bundle) {
        bk6 bk6Var = (bk6) this.a;
        bk6Var.M = true;
        try {
            ((lp3) a.i()).checkLocationSettings(bk6Var.O, new uj6(bk6Var, (byte) 1));
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override // f65
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
