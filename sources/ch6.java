// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch6 implements we, ko9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh6 b;

    public /* synthetic */ ch6(rh6 rh6Var, byte b) {
        this.a = b;
        this.b = rh6Var;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        rh6 rh6Var = this.b;
        rh6Var.m1.getOnItemClickListener().d(i, view);
        if (rh6Var.b2 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        rh6 rh6Var = this.b;
        switch (b) {
            case 0:
                rh6Var.E2.presentFragment(new PremiumPreviewFragment(0, null));
                rh6Var.dismiss();
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                rh6Var.V0();
                break;
        }
    }
}
