// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qh3 extends aue {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yr4 b;

    public qh3(rh3 rh3Var, qh3 qh3Var) {
        this.b = rh3Var;
    }

    @Override // aue
    public final View b(int i) {
        byte b = this.a;
        yr4 yr4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((rh3) yr4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + yr4Var + " does not have a view");
        }
    }

    @Override // aue
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((rh3) this.b).A0;
            default:
                return false;
        }
    }

    public qh3(yr4 yr4Var) {
        this.b = yr4Var;
    }
}
