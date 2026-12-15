// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma6 implements vd, tf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb6 b;

    public /* synthetic */ ma6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        bb6 bb6Var = this.b;
        bb6Var.j1.getOnItemClickListener().c(i, view);
        if (bb6Var.Y1 != 19) {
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
        bb6 bb6Var = this.b;
        switch (b) {
            case 0:
                bb6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                bb6Var.dismiss();
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                bb6Var.U0();
                break;
        }
    }
}
