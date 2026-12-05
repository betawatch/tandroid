// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gy5 extends n8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ ny5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy5(ny5 ny5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = ny5Var;
        this.p = viewGroup;
    }

    @Override // n8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        ny5 ny5Var = this.q;
        ny5Var.w(viewGroup);
        Runnable runnable = ny5Var.p;
        if (runnable != null) {
            runnable.run();
            ny5Var.p = null;
        }
    }
}
