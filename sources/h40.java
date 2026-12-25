// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h40 extends ng1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ r28 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h40(r28 r28Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = r28Var;
    }

    @Override // ng1
    public final void c(boolean z) {
        byte b = this.b;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                a50 a50Var = (a50) r28Var;
                a50Var.updateColors();
                sl2 sl2Var = a50Var.G1;
                if (sl2Var != null) {
                    sl2Var.a(hq.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) r28Var;
                c8 c8Var = photoViewer.J0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                a1d a1dVar = photoViewer.J2;
                if (a1dVar != null) {
                    a1dVar.s0(hq.w() || photoViewer.r);
                }
                sl2 sl2Var2 = photoViewer.A0;
                if (sl2Var2 != null) {
                    sl2Var2.a(hq.w());
                    break;
                }
                break;
        }
    }
}
