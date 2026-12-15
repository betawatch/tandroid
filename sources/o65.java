// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class o65 implements g65 {
    public final /* synthetic */ xp5 a;

    public o65(xp5 xp5Var) {
        this.a = xp5Var;
    }

    @Override // g65
    public final void onConnected(Bundle bundle) {
        ck6 ck6Var = (ck6) this.a;
        ck6Var.M = true;
        try {
            ((lp3) a.i()).checkLocationSettings(ck6Var.O, new vj6(ck6Var, (byte) 1));
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override // g65
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
