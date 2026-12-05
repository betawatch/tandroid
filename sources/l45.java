// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class l45 implements d45 {
    public final /* synthetic */ qn5 a;

    public l45(qn5 qn5Var) {
        this.a = qn5Var;
    }

    @Override // d45
    public final void onConnected(Bundle bundle) {
        uh6 uh6Var = (uh6) this.a;
        uh6Var.M = true;
        try {
            ((oo3) a.i()).checkLocationSettings(uh6Var.O, new nh6(uh6Var, (byte) 1));
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override // d45
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
