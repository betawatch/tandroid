// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa6 implements vd, wf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb6 b;

    public /* synthetic */ pa6(eb6 eb6Var, byte b) {
        this.a = b;
        this.b = eb6Var;
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        eb6 eb6Var = this.b;
        eb6Var.j1.getOnItemClickListener().c(i, view);
        if (eb6Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        eb6 eb6Var = this.b;
        switch (b) {
            case 0:
                eb6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                eb6Var.dismiss();
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                eb6Var.U0();
                break;
        }
    }
}
