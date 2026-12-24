// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fu1 extends FragmentContextView {
    public final /* synthetic */ byte a1;
    public final /* synthetic */ yx1 b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(yx1 yx1Var, Context context, yx1 yx1Var2, h8c h8cVar, byte b) {
        super(context, yx1Var2, null, true, h8cVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = yx1Var;
                super(context, yx1Var2, null, false, h8cVar);
                break;
            default:
                this.b1 = yx1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        yx1 yx1Var = this.b1;
        switch (b) {
            case 0:
                yx1Var.f1.j(yx1Var.t2, i == 0, true);
                break;
            default:
                yx1Var.f1.j(yx1Var.r2, i == 0, true);
                break;
        }
    }
}
