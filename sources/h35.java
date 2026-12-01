// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
