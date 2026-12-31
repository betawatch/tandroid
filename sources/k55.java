// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k55 implements c55 {
    public final /* synthetic */ wm5 a;

    public k55(wm5 wm5Var) {
        this.a = wm5Var;
    }

    @Override // c55
    public final void onConnected(Bundle bundle) {
        ih6 ih6Var = (ih6) this.a;
        ih6Var.P = true;
        try {
            ((oh2) a.i()).checkLocationSettings(ih6Var.R, new zg6(ih6Var, (byte) 0));
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override // c55
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
