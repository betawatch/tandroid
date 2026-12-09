// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hk3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ bm3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk3(bm3 bm3Var, Context context, bm3 bm3Var2, byte b) {
        super(context, bm3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = bm3Var;
                super(context, bm3Var2, false);
                break;
            default:
                this.Y0 = bm3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        bm3 bm3Var = this.Y0;
        switch (b) {
            case 0:
                bm3Var.L1.j(bm3Var.I1, i == 0, true);
                break;
            default:
                bm3Var.L1.j(bm3Var.K1, i == 0, true);
                break;
        }
    }
}
