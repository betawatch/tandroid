// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bg3 extends xpe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ eq4 b;

    public bg3(cg3 cg3Var, bg3 bg3Var) {
        this.b = cg3Var;
    }

    @Override // xpe
    public final View b(int i) {
        byte b = this.a;
        eq4 eq4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((cg3) eq4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + eq4Var + " does not have a view");
        }
    }

    @Override // xpe
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((cg3) this.b).A0;
            default:
                return false;
        }
    }

    public bg3(eq4 eq4Var) {
        this.b = eq4Var;
    }
}
