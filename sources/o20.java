// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o20 extends le1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kp7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o20(kp7 kp7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = kp7Var;
    }

    @Override // le1
    public final void c(boolean z) {
        byte b = this.b;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                i30 i30Var = (i30) kp7Var;
                i30Var.updateColors();
                li2 li2Var = i30Var.H1;
                if (li2Var != null) {
                    li2Var.a(gp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) kp7Var;
                a8 a8Var = photoViewer.G0;
                if (a8Var != null) {
                    a8Var.f(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                mic micVar = photoViewer.G2;
                if (micVar != null) {
                    micVar.s0(gp.w() || photoViewer.r);
                }
                li2 li2Var2 = photoViewer.x0;
                if (li2Var2 != null) {
                    li2Var2.a(gp.w());
                    break;
                }
                break;
        }
    }
}
