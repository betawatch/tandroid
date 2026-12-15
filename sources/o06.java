// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o06 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ v06 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o06(v06 v06Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = v06Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        v06 v06Var = this.q;
        v06Var.w(viewGroup);
        Runnable runnable = v06Var.p;
        if (runnable != null) {
            runnable.run();
            v06Var.p = null;
        }
    }
}
