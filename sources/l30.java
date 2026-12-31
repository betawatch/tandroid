// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l30 extends me1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ss7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l30(ss7 ss7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ss7Var;
    }

    @Override // me1
    public final void c(boolean z) {
        byte b = this.b;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                e40 e40Var = (e40) ss7Var;
                e40Var.updateColors();
                mh2 mh2Var = e40Var.G1;
                if (mh2Var != null) {
                    mh2Var.a(up.x());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ss7Var;
                c8 c8Var = photoViewer.J0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                bof bofVar = photoViewer.J2;
                if (bofVar != null) {
                    bofVar.s0(up.x() || photoViewer.r);
                }
                mh2 mh2Var2 = photoViewer.A0;
                if (mh2Var2 != null) {
                    mh2Var2.a(up.x());
                    break;
                }
                break;
        }
    }
}
