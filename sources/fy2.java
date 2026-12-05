// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fy2 extends n8 {
    public final /* synthetic */ ky2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy2(ky2 ky2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = ky2Var;
    }

    @Override // n8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        oy2 oy2Var = this.p.a;
        oy2Var.k = null;
        oy2Var.K = false;
        if (oy2Var.R) {
            oy2Var.b();
        }
    }
}
