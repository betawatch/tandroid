// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class d45 implements v35 {
    public final /* synthetic */ jn5 a;

    public d45(jn5 jn5Var) {
        this.a = jn5Var;
    }

    @Override // v35
    public final void onConnected(Bundle bundle) {
        kh6 kh6Var = (kh6) this.a;
        kh6Var.M = true;
        try {
            ((oo3) a.i()).checkLocationSettings(kh6Var.O, new dh6(kh6Var, (byte) 1));
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override // v35
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
