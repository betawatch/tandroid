// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b45 implements t35 {
    public final /* synthetic */ hn5 a;

    public b45(hn5 hn5Var) {
        this.a = hn5Var;
    }

    @Override // t35
    public final void onConnected(Bundle bundle) {
        ih6 ih6Var = (ih6) this.a;
        ih6Var.M = true;
        try {
            ((no3) a.i()).checkLocationSettings(ih6Var.O, new bh6(ih6Var, (byte) 1));
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    @Override // t35
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
