// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o35 implements g35 {
    public final /* synthetic */ yk5 a;

    public o35(yk5 yk5Var) {
        this.a = yk5Var;
    }

    @Override // g35
    public final void onConnected(Bundle bundle) {
        df6 df6Var = (df6) this.a;
        df6Var.P = true;
        try {
            ((qg2) a.i()).checkLocationSettings(df6Var.R, new ue6(df6Var, (byte) 0));
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // g35
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
