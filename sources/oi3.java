// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oi3 extends mye {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ dt4 b;

    public oi3(pi3 pi3Var, oi3 oi3Var) {
        this.b = pi3Var;
    }

    @Override // mye
    public final View b(int i) {
        byte b = this.a;
        dt4 dt4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((pi3) dt4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + dt4Var + " does not have a view");
        }
    }

    @Override // mye
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((pi3) this.b).A0;
            default:
                return false;
        }
    }

    public oi3(dt4 dt4Var) {
        this.b = dt4Var;
    }
}
