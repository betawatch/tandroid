// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n20 extends le1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nt7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n20(nt7 nt7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = nt7Var;
    }

    @Override // le1
    public final void c(boolean z) {
        byte b = this.b;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                g30 g30Var = (g30) nt7Var;
                g30Var.updateColors();
                ti2 ti2Var = g30Var.D1;
                if (ti2Var != null) {
                    ti2Var.a(to.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) nt7Var;
                b8 b8Var = photoViewer.G0;
                if (b8Var != null) {
                    b8Var.f(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                bnc bncVar = photoViewer.G2;
                if (bncVar != null) {
                    bncVar.s0(to.w() || photoViewer.r);
                }
                ti2 ti2Var2 = photoViewer.x0;
                if (ti2Var2 != null) {
                    ti2Var2.a(to.w());
                    break;
                }
                break;
        }
    }
}
