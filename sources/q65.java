// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class q65 implements i65 {
    public final /* synthetic */ zp5 a;

    public q65(zp5 zp5Var) {
        this.a = zp5Var;
    }

    @Override // i65
    public final void onConnected(Bundle bundle) {
        ek6 ek6Var = (ek6) this.a;
        ek6Var.M = true;
        try {
            ((lp3) a.i()).checkLocationSettings(ek6Var.O, new xj6(ek6Var, (byte) 1));
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override // i65
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
