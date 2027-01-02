// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kr1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ ku1 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr1(ku1 ku1Var, Context context, ku1 ku1Var2, ave aveVar, byte b) {
        super(context, ku1Var2, null, true, aveVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = ku1Var;
                super(context, ku1Var2, null, false, aveVar);
                break;
            default:
                this.b1 = ku1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        ku1 ku1Var = this.b1;
        switch (b) {
            case 0:
                ku1Var.f1.j(ku1Var.t2, i == 0, true);
                break;
            default:
                ku1Var.f1.j(ku1Var.r2, i == 0, true);
                break;
        }
    }
}
