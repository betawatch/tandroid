// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jc5 implements bc5 {
    public final /* synthetic */ uv5 a;

    public jc5(uv5 uv5Var) {
        this.a = uv5Var;
    }

    @Override // bc5
    public final void onConnected(Bundle bundle) {
        pq6 pq6Var = (pq6) this.a;
        pq6Var.P = true;
        try {
            ((z63) a.i()).checkLocationSettings(pq6Var.R, new iq6(pq6Var, (byte) 1));
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override // bc5
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
