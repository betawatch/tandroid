// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah6 implements we, kn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph6 b;

    public /* synthetic */ ah6(ph6 ph6Var, byte b) {
        this.a = b;
        this.b = ph6Var;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        ph6 ph6Var = this.b;
        ph6Var.m1.getOnItemClickListener().d(i, view);
        if (ph6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ph6 ph6Var = this.b;
        switch (b) {
            case 0:
                ph6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                ph6Var.dismiss();
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                ph6Var.V0();
                break;
        }
    }
}
