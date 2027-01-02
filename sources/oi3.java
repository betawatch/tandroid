// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oi3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ dk3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi3(dk3 dk3Var, Context context, dk3 dk3Var2, byte b) {
        super(context, dk3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = dk3Var;
                super(context, dk3Var2, false);
                break;
            default:
                this.b1 = dk3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        dk3 dk3Var = this.b1;
        switch (b) {
            case 0:
                dk3Var.O1.j(dk3Var.L1, i == 0, true);
                break;
            default:
                dk3Var.O1.j(dk3Var.N1, i == 0, true);
                break;
        }
    }
}
