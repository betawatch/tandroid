// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bi3 extends gwe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ os4 b;

    public bi3(ci3 ci3Var, bi3 bi3Var) {
        this.b = ci3Var;
    }

    @Override // gwe
    public final View b(int i) {
        byte b = this.a;
        os4 os4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((ci3) os4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + os4Var + " does not have a view");
        }
    }

    @Override // gwe
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((ci3) this.b).A0;
            default:
                return false;
        }
    }

    public bi3(os4 os4Var) {
        this.b = os4Var;
    }
}
