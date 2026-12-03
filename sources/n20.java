// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class n20 extends le1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ as7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n20(as7 as7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = as7Var;
    }

    @Override // le1
    public final void c(boolean z) {
        byte b = this.b;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                g30 g30Var = (g30) as7Var;
                g30Var.updateColors();
                ui2 ui2Var = g30Var.D1;
                if (ui2Var != null) {
                    ui2Var.a(to.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) as7Var;
                a8 a8Var = photoViewer.G0;
                if (a8Var != null) {
                    a8Var.f(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                mlc mlcVar = photoViewer.G2;
                if (mlcVar != null) {
                    mlcVar.s0(to.w() || photoViewer.r);
                }
                ui2 ui2Var2 = photoViewer.x0;
                if (ui2Var2 != null) {
                    ui2Var2.a(to.w());
                    break;
                }
                break;
        }
    }
}
