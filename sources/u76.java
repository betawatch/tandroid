// default package

import android.view.View;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u76 implements md, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j86 b;

    public /* synthetic */ u76(j86 j86Var, byte b) {
        this.a = b;
        this.b = j86Var;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        j86 j86Var = this.b;
        j86Var.j1.getOnItemClickListener().c(i, view);
        if (j86Var.Y1 != 19) {
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        j86 j86Var = this.b;
        switch (b) {
            case 0:
                j86Var.B2.presentFragment(new PremiumPreviewFragment(0, null));
                j86Var.dismiss();
                pdVar.dismiss();
                break;
            default:
                pdVar.dismiss();
                j86Var.U0();
                break;
        }
    }
}
