// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o10 extends md1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ap7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o10(ap7 ap7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ap7Var;
    }

    @Override // md1
    public final void c(boolean z) {
        byte b = this.b;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                i20 i20Var = (i20) ap7Var;
                i20Var.updateColors();
                mh2 mh2Var = i20Var.H1;
                if (mh2Var != null) {
                    mh2Var.a(fo.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ap7Var;
                a8 a8Var = photoViewer.G0;
                if (a8Var != null) {
                    a8Var.f(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                bic bicVar = photoViewer.G2;
                if (bicVar != null) {
                    bicVar.s0(fo.w() || photoViewer.r);
                }
                mh2 mh2Var2 = photoViewer.x0;
                if (mh2Var2 != null) {
                    mh2Var2.a(fo.w());
                    break;
                }
                break;
        }
    }
}
