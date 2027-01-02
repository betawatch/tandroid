// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jg3 extends eyh {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sp4 b;

    public jg3(kg3 kg3Var, jg3 jg3Var) {
        this.b = kg3Var;
    }

    @Override // eyh
    public final View b(int i) {
        byte b = this.a;
        sp4 sp4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((kg3) sp4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + sp4Var + " does not have a view");
        }
    }

    @Override // eyh
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((kg3) this.b).D0;
            default:
                return false;
        }
    }

    public jg3(sp4 sp4Var) {
        this.b = sp4Var;
    }
}
