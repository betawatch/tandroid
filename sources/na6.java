// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na6 implements vd, uf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb6 b;

    public /* synthetic */ na6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        cb6 cb6Var = this.b;
        cb6Var.j1.getOnItemClickListener().c(i, view);
        if (cb6Var.Y1 != 19) {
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
        cb6 cb6Var = this.b;
        switch (b) {
            case 0:
                cb6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                cb6Var.dismiss();
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                cb6Var.U0();
                break;
        }
    }
}
