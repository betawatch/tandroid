// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta6 implements re, af9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb6 b;

    public /* synthetic */ ta6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override // af9
    public final boolean f(int i, View view) {
        gb6 gb6Var = this.b;
        gb6Var.m1.getOnItemClickListener().f(i, view);
        if (gb6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                gb6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                gb6Var.dismiss();
                zeVar.dismiss();
                break;
            default:
                zeVar.dismiss();
                gb6Var.V0();
                break;
        }
    }
}
