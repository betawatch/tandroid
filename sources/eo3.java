// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eo3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ yp3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo3(yp3 yp3Var, Context context, yp3 yp3Var2, byte b) {
        super(context, yp3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = yp3Var;
                super(context, yp3Var2, false);
                break;
            default:
                this.b1 = yp3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        yp3 yp3Var = this.b1;
        switch (b) {
            case 0:
                yp3Var.O1.j(yp3Var.L1, i == 0, true);
                break;
            default:
                yp3Var.O1.j(yp3Var.N1, i == 0, true);
                break;
        }
    }
}
