// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf6 implements wd, rm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig6 b;

    public /* synthetic */ tf6(ig6 ig6Var, byte b) {
        this.a = b;
        this.b = ig6Var;
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        ig6 ig6Var = this.b;
        ig6Var.m1.getOnItemClickListener().d(i, view);
        if (ig6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                ig6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                ig6Var.dismiss();
                eeVar.dismiss();
                break;
            default:
                eeVar.dismiss();
                ig6Var.U0();
                break;
        }
    }
}
