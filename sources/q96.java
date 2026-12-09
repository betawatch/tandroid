// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q96 implements vd, xe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa6 b;

    public /* synthetic */ q96(fa6 fa6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        fa6 fa6Var = this.b;
        fa6Var.j1.getOnItemClickListener().d(i, view);
        if (fa6Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                fa6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                fa6Var.dismiss();
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                fa6Var.U0();
                break;
        }
    }
}
