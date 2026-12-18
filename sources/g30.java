// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g30 extends pf1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ r18 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g30(r18 r18Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = r18Var;
    }

    @Override // pf1
    public final void c(boolean z) {
        byte b = this.b;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                z30 z30Var = (z30) r18Var;
                z30Var.updateColors();
                rk2 rk2Var = z30Var.G1;
                if (rk2Var != null) {
                    rk2Var.a(hp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) r18Var;
                c8 c8Var = photoViewer.J0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                b0d b0dVar = photoViewer.J2;
                if (b0dVar != null) {
                    b0dVar.s0(hp.w() || photoViewer.r);
                }
                rk2 rk2Var2 = photoViewer.A0;
                if (rk2Var2 != null) {
                    rk2Var2.a(hp.w());
                    break;
                }
                break;
        }
    }
}
