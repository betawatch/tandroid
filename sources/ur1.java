// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ur1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ ov1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur1(ov1 ov1Var, Context context, ov1 ov1Var2, atb atbVar, byte b) {
        super(context, ov1Var2, null, true, atbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = ov1Var;
                super(context, ov1Var2, null, false, atbVar);
                break;
            default:
                this.Y0 = ov1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        ov1 ov1Var = this.Y0;
        switch (b) {
            case 0:
                ov1Var.b1.j(ov1Var.p2, i == 0, true);
                break;
            default:
                ov1Var.b1.j(ov1Var.n2, i == 0, true);
                break;
        }
    }
}
