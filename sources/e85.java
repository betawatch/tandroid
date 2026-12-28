// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e85 implements w75 {
    public final /* synthetic */ aq5 a;

    public e85(aq5 aq5Var) {
        this.a = aq5Var;
    }

    @Override // w75
    public final void onConnected(Bundle bundle) {
        ek6 ek6Var = (ek6) this.a;
        ek6Var.P = true;
        try {
            ((bl2) a.i()).checkLocationSettings(ek6Var.R, new xj6(ek6Var, (byte) 1));
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override // w75
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
