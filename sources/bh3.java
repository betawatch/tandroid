// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bh3 extends oqe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ jq4 b;

    public bh3(ch3 ch3Var, bh3 bh3Var) {
        this.b = ch3Var;
    }

    @Override // oqe
    public final View b(int i) {
        byte b = this.a;
        jq4 jq4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((ch3) jq4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + jq4Var + " does not have a view");
        }
    }

    @Override // oqe
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((ch3) this.b).A0;
            default:
                return false;
        }
    }

    public bh3(jq4 jq4Var) {
        this.b = jq4Var;
    }
}
