// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class li3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ gk3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li3(gk3 gk3Var, Context context, gk3 gk3Var2, byte b) {
        super(context, gk3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = gk3Var;
                super(context, gk3Var2, false);
                break;
            default:
                this.Y0 = gk3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        gk3 gk3Var = this.Y0;
        switch (b) {
            case 0:
                gk3Var.L1.j(gk3Var.I1, i == 0, true);
                break;
            default:
                gk3Var.L1.j(gk3Var.K1, i == 0, true);
                break;
        }
    }
}
