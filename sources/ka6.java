// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka6 implements vd, qf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za6 b;

    public /* synthetic */ ka6(za6 za6Var, byte b) {
        this.a = b;
        this.b = za6Var;
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        za6 za6Var = this.b;
        za6Var.j1.getOnItemClickListener().c(i, view);
        if (za6Var.Y1 != 19) {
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
        za6 za6Var = this.b;
        switch (b) {
            case 0:
                za6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                za6Var.dismiss();
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                za6Var.U0();
                break;
        }
    }
}
