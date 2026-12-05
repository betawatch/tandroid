// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hs1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ bw1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(bw1 bw1Var, Context context, bw1 bw1Var2, hvb hvbVar, byte b) {
        super(context, bw1Var2, null, true, hvbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = bw1Var;
                super(context, bw1Var2, null, false, hvbVar);
                break;
            default:
                this.Y0 = bw1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        bw1 bw1Var = this.Y0;
        switch (b) {
            case 0:
                bw1Var.b1.j(bw1Var.p2, i == 0, true);
                break;
            default:
                bw1Var.b1.j(bw1Var.n2, i == 0, true);
                break;
        }
    }
}
