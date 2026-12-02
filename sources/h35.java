// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class h35 implements z25 {
    public final /* synthetic */ nm5 a;

    public h35(nm5 nm5Var) {
        this.a = nm5Var;
    }

    @Override // z25
    public final void onConnected(Bundle bundle) {
        og6 og6Var = (og6) this.a;
        og6Var.M = true;
        try {
            ((un3) a.i()).checkLocationSettings(og6Var.O, new hg6(og6Var, (byte) 1));
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override // z25
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
