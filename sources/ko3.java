// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ko3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ eq3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko3(eq3 eq3Var, Context context, eq3 eq3Var2, byte b) {
        super(context, eq3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = eq3Var;
                super(context, eq3Var2, false);
                break;
            default:
                this.b1 = eq3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        eq3 eq3Var = this.b1;
        switch (b) {
            case 0:
                eq3Var.O1.j(eq3Var.L1, i == 0, true);
                break;
            default:
                eq3Var.O1.j(eq3Var.N1, i == 0, true);
                break;
        }
    }
}
