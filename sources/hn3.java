// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hn3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ bp3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn3(bp3 bp3Var, Context context, bp3 bp3Var2, byte b) {
        super(context, bp3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = bp3Var;
                super(context, bp3Var2, false);
                break;
            default:
                this.b1 = bp3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        bp3 bp3Var = this.b1;
        switch (b) {
            case 0:
                bp3Var.O1.j(bp3Var.L1, i == 0, true);
                break;
            default:
                bp3Var.O1.j(bp3Var.N1, i == 0, true);
                break;
        }
    }
}
