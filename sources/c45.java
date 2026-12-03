// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
