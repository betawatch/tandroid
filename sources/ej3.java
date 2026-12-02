// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ej3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ yk3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej3(yk3 yk3Var, Context context, yk3 yk3Var2, byte b) {
        super(context, yk3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = yk3Var;
                super(context, yk3Var2, false);
                break;
            default:
                this.Y0 = yk3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        yk3 yk3Var = this.Y0;
        switch (b) {
            case 0:
                yk3Var.L1.j(yk3Var.I1, i == 0, true);
                break;
            default:
                yk3Var.L1.j(yk3Var.K1, i == 0, true);
                break;
        }
    }
}
