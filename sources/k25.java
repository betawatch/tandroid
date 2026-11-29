// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class k25 implements c25 {
    public final /* synthetic */ hl5 a;

    public k25(hl5 hl5Var) {
        this.a = hl5Var;
    }

    @Override // c25
    public final void onConnected(Bundle bundle) {
        hf6 hf6Var = (hf6) this.a;
        hf6Var.M = true;
        try {
            ((wn3) a.i()).checkLocationSettings(hf6Var.O, new af6(hf6Var, (byte) 1));
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override // c25
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
