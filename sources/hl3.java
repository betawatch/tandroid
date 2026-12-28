// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hl3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ zm3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl3(zm3 zm3Var, Context context, zm3 zm3Var2, byte b) {
        super(context, zm3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = zm3Var;
                super(context, zm3Var2, false);
                break;
            default:
                this.b1 = zm3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        zm3 zm3Var = this.b1;
        switch (b) {
            case 0:
                zm3Var.O1.j(zm3Var.L1, i == 0, true);
                break;
            default:
                zm3Var.O1.j(zm3Var.N1, i == 0, true);
                break;
        }
    }
}
