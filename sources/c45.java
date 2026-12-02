// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class c45 implements u35 {
    public final /* synthetic */ in5 a;

    public c45(in5 in5Var) {
        this.a = in5Var;
    }

    @Override // u35
    public final void onConnected(Bundle bundle) {
        jh6 jh6Var = (jh6) this.a;
        jh6Var.M = true;
        try {
            ((no3) a.i()).checkLocationSettings(jh6Var.O, new ch6(jh6Var, (byte) 1));
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override // u35
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
