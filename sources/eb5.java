// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class eb5 implements wa5 {
    public final /* synthetic */ ru5 a;

    public eb5(ru5 ru5Var) {
        this.a = ru5Var;
    }

    @Override // wa5
    public final void onConnected(Bundle bundle) {
        jp6 jp6Var = (jp6) this.a;
        jp6Var.P = true;
        try {
            ((re3) a.i()).checkLocationSettings(jp6Var.R, new cp6(jp6Var, (byte) 1));
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // wa5
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
