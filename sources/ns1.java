// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ns1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ yv1 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns1(yv1 yv1Var, Context context, yv1 yv1Var2, ule uleVar, byte b) {
        super(context, yv1Var2, null, true, uleVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = yv1Var;
                super(context, yv1Var2, null, false, uleVar);
                break;
            default:
                this.b1 = yv1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        yv1 yv1Var = this.b1;
        switch (b) {
            case 0:
                yv1Var.f1.j(yv1Var.t2, i == 0, true);
                break;
            default:
                yv1Var.f1.j(yv1Var.r2, i == 0, true);
                break;
        }
    }
}
