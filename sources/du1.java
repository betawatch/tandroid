// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class du1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ wx1 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du1(wx1 wx1Var, Context context, wx1 wx1Var2, z6c z6cVar, byte b) {
        super(context, wx1Var2, null, true, z6cVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = wx1Var;
                super(context, wx1Var2, null, false, z6cVar);
                break;
            default:
                this.b1 = wx1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        wx1 wx1Var = this.b1;
        switch (b) {
            case 0:
                wx1Var.f1.j(wx1Var.t2, i == 0, true);
                break;
            default:
                wx1Var.f1.j(wx1Var.r2, i == 0, true);
                break;
        }
    }
}
