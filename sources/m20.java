// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m20 extends ke1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zr7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m20(zr7 zr7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = zr7Var;
    }

    @Override // ke1
    public final void c(boolean z) {
        byte b = this.b;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                f30 f30Var = (f30) zr7Var;
                f30Var.updateColors();
                ti2 ti2Var = f30Var.D1;
                if (ti2Var != null) {
                    ti2Var.a(so.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) zr7Var;
                a8 a8Var = photoViewer.G0;
                if (a8Var != null) {
                    a8Var.f(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                llc llcVar = photoViewer.G2;
                if (llcVar != null) {
                    llcVar.s0(so.w() || photoViewer.r);
                }
                ti2 ti2Var2 = photoViewer.x0;
                if (ti2Var2 != null) {
                    ti2Var2.a(so.w());
                    break;
                }
                break;
        }
    }
}
