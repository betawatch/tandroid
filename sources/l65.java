// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l65 implements d65 {
    public final /* synthetic */ up5 a;

    public l65(up5 up5Var) {
        this.a = up5Var;
    }

    @Override // d65
    public final void onConnected(Bundle bundle) {
        zj6 zj6Var = (zj6) this.a;
        zj6Var.M = true;
        try {
            ((jp3) a.i()).checkLocationSettings(zj6Var.O, new sj6(zj6Var, (byte) 1));
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // d65
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
