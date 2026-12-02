// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m20 extends ke1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ as7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m20(as7 as7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = as7Var;
    }

    @Override // ke1
    public final void c(boolean z) {
        byte b = this.b;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                f30 f30Var = (f30) as7Var;
                f30Var.updateColors();
                ti2 ti2Var = f30Var.D1;
                if (ti2Var != null) {
                    ti2Var.a(so.w());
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
                    mlcVar.s0(so.w() || photoViewer.r);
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
