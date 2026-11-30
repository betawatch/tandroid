// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jr1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ cv1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(cv1 cv1Var, Context context, cv1 cv1Var2, kqb kqbVar, byte b) {
        super(context, cv1Var2, null, true, kqbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = cv1Var;
                super(context, cv1Var2, null, false, kqbVar);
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
