// default package

import android.content.Context;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tk3 extends FragmentContextView {
    public final /* synthetic */ byte X0;
    public final /* synthetic */ nm3 Y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk3(nm3 nm3Var, Context context, nm3 nm3Var2, byte b) {
        super(context, nm3Var2, true);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = nm3Var;
                super(context, nm3Var2, false);
                break;
            default:
                this.Y0 = nm3Var;
                break;
        }
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.X0;
        nm3 nm3Var = this.Y0;
        switch (b) {
            case 0:
                nm3Var.L1.j(nm3Var.I1, i == 0, true);
                break;
            default:
                nm3Var.L1.j(nm3Var.K1, i == 0, true);
                break;
        }
    }
}
