// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mc5 implements ec5 {
    public final /* synthetic */ yv5 a;

    public mc5(yv5 yv5Var) {
        this.a = yv5Var;
    }

    @Override // ec5
    public final void onConnected(Bundle bundle) {
        sq6 sq6Var = (sq6) this.a;
        sq6Var.P = true;
        try {
            ((b73) a.i()).checkLocationSettings(sq6Var.R, new lq6(sq6Var, (byte) 1));
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override // ec5
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
