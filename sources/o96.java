// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o96 implements ud, oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da6 b;

    public /* synthetic */ o96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        da6 da6Var = this.b;
        da6Var.j1.getOnItemClickListener().d(i, view);
        if (da6Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                da6Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                da6Var.dismiss();
                ceVar.dismiss();
                break;
            default:
                ceVar.dismiss();
                da6Var.U0();
                break;
        }
    }
}
