// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hs1 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ zv1 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(zv1 zv1Var, Context context, zv1 zv1Var2, wqb wqbVar, byte b) {
        super(context, zv1Var2, null, true, wqbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = zv1Var;
                super(context, zv1Var2, null, false, wqbVar);
                break;
            default:
                this.Y0 = zv1Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        zv1 zv1Var = this.Y0;
        switch (b) {
            case 0:
                zv1Var.b1.j(zv1Var.p2, i == 0, true);
                break;
            default:
                zv1Var.b1.j(zv1Var.n2, i == 0, true);
                break;
        }
    }
}
