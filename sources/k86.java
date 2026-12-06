// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k86 implements td, sd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z86 b;

    public /* synthetic */ k86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        z86 z86Var = this.b;
        z86Var.j1.getOnItemClickListener().d(i, view);
        if (z86Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                z86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                z86Var.dismiss();
                wdVar.dismiss();
                break;
            default:
                wdVar.dismiss();
                z86Var.U0();
                break;
        }
    }
}
