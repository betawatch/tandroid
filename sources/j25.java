// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class j25 implements b25 {
    public final /* synthetic */ ql5 a;

    public j25(ql5 ql5Var) {
        this.a = ql5Var;
    }

    @Override // b25
    public final void onConnected(Bundle bundle) {
        rf6 rf6Var = (rf6) this.a;
        rf6Var.M = true;
        try {
            ((cn3) a.i()).checkLocationSettings(rf6Var.O, new kf6(rf6Var, (byte) 1));
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override // b25
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
