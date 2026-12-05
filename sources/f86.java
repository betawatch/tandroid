// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f86 implements nd, jd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u86 b;

    public /* synthetic */ f86(u86 u86Var, byte b) {
        this.a = b;
        this.b = u86Var;
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        u86 u86Var = this.b;
        u86Var.j1.getOnItemClickListener().c(i, view);
        if (u86Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        u86 u86Var = this.b;
        switch (b) {
            case 0:
                u86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                u86Var.dismiss();
                qdVar.dismiss();
                break;
            default:
                qdVar.dismiss();
                u86Var.U0();
                break;
        }
    }
}
