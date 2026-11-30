// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ii3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ dk3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii3(dk3 dk3Var, Context context, dk3 dk3Var2, byte b) {
        super(context, dk3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = dk3Var;
                super(context, dk3Var2, false);
                break;
            default:
                this.Y0 = dk3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        dk3 dk3Var = this.Y0;
        switch (b) {
            case 0:
                dk3Var.L1.j(dk3Var.I1, i == 0, true);
                break;
            default:
                dk3Var.L1.j(dk3Var.K1, i == 0, true);
                break;
        }
    }
}
