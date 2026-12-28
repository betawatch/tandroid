// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bj3 extends amh {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zt4 b;

    public bj3(cj3 cj3Var, bj3 bj3Var) {
        this.b = cj3Var;
    }

    @Override // amh
    public final View b(int i) {
        byte b = this.a;
        zt4 zt4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((cj3) zt4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + zt4Var + " does not have a view");
        }
    }

    @Override // amh
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((cj3) this.b).D0;
            default:
                return false;
        }
    }

    public bj3(zt4 zt4Var) {
        this.b = zt4Var;
    }
}
