// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f40 extends ig1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ m28 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f40(m28 m28Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = m28Var;
    }

    @Override // ig1
    public final void c(boolean z) {
        byte b = this.b;
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                y40 y40Var = (y40) m28Var;
                y40Var.updateColors();
                kl2 kl2Var = y40Var.G1;
                if (kl2Var != null) {
                    kl2Var.a(fq.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) m28Var;
                c8 c8Var = photoViewer.J0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                cke ckeVar = photoViewer.J2;
                if (ckeVar != null) {
                    ckeVar.s0(fq.w() || photoViewer.r);
                }
                kl2 kl2Var2 = photoViewer.A0;
                if (kl2Var2 != null) {
                    kl2Var2.a(fq.w());
                    break;
                }
                break;
        }
    }
}
