// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i35 implements a35 {
    public final /* synthetic */ om5 a;

    public i35(om5 om5Var) {
        this.a = om5Var;
    }

    @Override // a35
    public final void onConnected(Bundle bundle) {
        pg6 pg6Var = (pg6) this.a;
        pg6Var.M = true;
        try {
            ((vn3) a.i()).checkLocationSettings(pg6Var.O, new ig6(pg6Var, (byte) 1));
        } catch (Throwable th) {
            ae4.g(th, true);
        }
    }

    @Override // a35
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
