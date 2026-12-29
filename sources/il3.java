// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class il3 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ an3 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il3(an3 an3Var, Context context, an3 an3Var2, byte b) {
        super(context, an3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = an3Var;
                super(context, an3Var2, false);
                break;
            default:
                this.b1 = an3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        an3 an3Var = this.b1;
        switch (b) {
            case 0:
                an3Var.O1.j(an3Var.L1, i == 0, true);
                break;
            default:
                an3Var.O1.j(an3Var.N1, i == 0, true);
                break;
        }
    }
}
