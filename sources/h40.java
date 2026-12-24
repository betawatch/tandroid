// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h40 extends pg1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f38 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h40(f38 f38Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = f38Var;
    }

    @Override // pg1
    public final void c(boolean z) {
        byte b = this.b;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                a50 a50Var = (a50) f38Var;
                a50Var.updateColors();
                ul2 ul2Var = a50Var.G1;
                if (ul2Var != null) {
                    ul2Var.a(hq.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) f38Var;
                c8 c8Var = photoViewer.J0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                m2d m2dVar = photoViewer.J2;
                if (m2dVar != null) {
                    m2dVar.s0(hq.w() || photoViewer.r);
                }
                ul2 ul2Var2 = photoViewer.A0;
                if (ul2Var2 != null) {
                    ul2Var2.a(hq.w());
                    break;
                }
                break;
        }
    }
}
