// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q30 extends af1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q30(uv7 uv7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = uv7Var;
    }

    @Override // af1
    public final void c(boolean z) {
        byte b = this.b;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                j40 j40Var = (j40) uv7Var;
                j40Var.updateColors();
                yi2 yi2Var = j40Var.G1;
                if (yi2Var != null) {
                    yi2Var.a(sp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) uv7Var;
                a8 a8Var = photoViewer.J0;
                if (a8Var != null) {
                    a8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                ccf ccfVar = photoViewer.J2;
                if (ccfVar != null) {
                    ccfVar.s0(sp.w() || photoViewer.r);
                }
                yi2 yi2Var2 = photoViewer.A0;
                if (yi2Var2 != null) {
                    yi2Var2.a(sp.w());
                    break;
                }
                break;
        }
    }
}
