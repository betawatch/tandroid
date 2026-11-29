// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u56 implements fe, k99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j66 b;

    public /* synthetic */ u56(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        j66 j66Var = this.b;
        j66Var.n1.getOnItemClickListener().d(i, view);
        if (j66Var.c2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                j66Var.F2.presentFragment(new PremiumPreviewFragment(0, null));
                j66Var.dismiss();
                ieVar.dismiss();
                break;
            default:
                ieVar.dismiss();
                j66Var.a1();
                break;
        }
    }
}
