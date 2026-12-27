// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f40 extends jg1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a38 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f40(a38 a38Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = a38Var;
    }

    @Override // jg1
    public final void c(boolean z) {
        byte b = this.b;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                y40 y40Var = (y40) a38Var;
                y40Var.updateColors();
                ll2 ll2Var = y40Var.G1;
                if (ll2Var != null) {
                    ll2Var.a(fq.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) a38Var;
                c8 c8Var = photoViewer.J0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                rle rleVar = photoViewer.J2;
                if (rleVar != null) {
                    rleVar.s0(fq.w() || photoViewer.r);
                }
                ll2 ll2Var2 = photoViewer.A0;
                if (ll2Var2 != null) {
                    ll2Var2.a(fq.w());
                    break;
                }
                break;
        }
    }
}
