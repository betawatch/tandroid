// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mh3 extends cyh {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ mr4 b;

    public mh3(nh3 nh3Var, mh3 mh3Var) {
        this.b = nh3Var;
    }

    @Override // cyh
    public final View b(int i) {
        byte b = this.a;
        mr4 mr4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((nh3) mr4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + mr4Var + " does not have a view");
        }
    }

    @Override // cyh
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((nh3) this.b).D0;
            default:
                return false;
        }
    }

    public mh3(mr4 mr4Var) {
        this.b = mr4Var;
    }
}
