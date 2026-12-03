// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class is1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ cw1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is1(cw1 cw1Var, Context context, cw1 cw1Var2, stb stbVar, byte b) {
        super(context, cw1Var2, null, true, stbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = cw1Var;
                super(context, cw1Var2, null, false, stbVar);
                break;
            default:
                this.Y0 = cw1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        cw1 cw1Var = this.Y0;
        switch (b) {
            case 0:
                cw1Var.b1.j(cw1Var.p2, i == 0, true);
                break;
            default:
                cw1Var.b1.j(cw1Var.n2, i == 0, true);
                break;
        }
    }
}
