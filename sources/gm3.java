// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gm3 extends vbf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ey4 b;

    public gm3(hm3 hm3Var, gm3 gm3Var) {
        this.b = hm3Var;
    }

    @Override // vbf
    public final View b(int i) {
        byte b = this.a;
        ey4 ey4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((hm3) ey4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + ey4Var + " does not have a view");
        }
    }

    @Override // vbf
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((hm3) this.b).D0;
            default:
                return false;
        }
    }

    public gm3(ey4 ey4Var) {
        this.b = ey4Var;
    }
}
