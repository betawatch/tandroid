// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ss1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ kw1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss1(kw1 kw1Var, Context context, kw1 kw1Var2, iwb iwbVar, byte b) {
        super(context, kw1Var2, null, true, iwbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = kw1Var;
                super(context, kw1Var2, null, false, iwbVar);
                break;
            default:
                this.Y0 = kw1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        kw1 kw1Var = this.Y0;
        switch (b) {
            case 0:
                kw1Var.b1.j(kw1Var.p2, i == 0, true);
                break;
            default:
                kw1Var.b1.j(kw1Var.n2, i == 0, true);
                break;
        }
    }
}
