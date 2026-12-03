// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t76 implements md, bc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i86 b;

    public /* synthetic */ t76(i86 i86Var, byte b) {
        this.a = b;
        this.b = i86Var;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        i86 i86Var = this.b;
        i86Var.j1.getOnItemClickListener().c(i, view);
        if (i86Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        i86 i86Var = this.b;
        switch (b) {
            case 0:
                i86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                i86Var.dismiss();
                pdVar.dismiss();
                break;
            default:
                pdVar.dismiss();
                i86Var.U0();
                break;
        }
    }
}
