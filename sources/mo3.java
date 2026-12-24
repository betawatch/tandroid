// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mo3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ gq3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo3(gq3 gq3Var, Context context, gq3 gq3Var2, byte b) {
        super(context, gq3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = gq3Var;
                super(context, gq3Var2, false);
                break;
            default:
                this.b1 = gq3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        gq3 gq3Var = this.b1;
        switch (b) {
            case 0:
                gq3Var.O1.j(gq3Var.L1, i == 0, true);
                break;
            default:
                gq3Var.O1.j(gq3Var.N1, i == 0, true);
                break;
        }
    }
}
