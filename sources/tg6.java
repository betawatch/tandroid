// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg6 implements ve, fn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ tg6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        ih6 ih6Var = this.b;
        ih6Var.m1.getOnItemClickListener().e(i, view);
        if (ih6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ih6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                ih6Var.dismiss();
                dfVar.dismiss();
                break;
            default:
                dfVar.dismiss();
                ih6Var.V0();
                break;
        }
    }
}
