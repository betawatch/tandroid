// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fc5 implements xb5 {
    public final /* synthetic */ nv5 a;

    public fc5(nv5 nv5Var) {
        this.a = nv5Var;
    }

    @Override // xb5
    public final void onConnected(Bundle bundle) {
        jq6 jq6Var = (jq6) this.a;
        jq6Var.P = true;
        try {
            ((s63) a.i()).checkLocationSettings(jq6Var.R, new cq6(jq6Var, (byte) 1));
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    @Override // xb5
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
