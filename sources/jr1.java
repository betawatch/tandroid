// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jr1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ cv1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(cv1 cv1Var, Context context, cv1 cv1Var2, trb trbVar, byte b) {
        super(context, cv1Var2, null, true, trbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = cv1Var;
                super(context, cv1Var2, null, false, trbVar);
                break;
            default:
                this.Y0 = cv1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        cv1 cv1Var = this.Y0;
        switch (b) {
            case 0:
                cv1Var.b1.j(cv1Var.p2, i == 0, true);
                break;
            default:
                cv1Var.b1.j(cv1Var.n2, i == 0, true);
                break;
        }
    }
}
