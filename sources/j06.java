// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j06 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ q06 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j06(q06 q06Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = q06Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        q06 q06Var = this.q;
        q06Var.w(viewGroup);
        Runnable runnable = q06Var.p;
        if (runnable != null) {
            runnable.run();
            q06Var.p = null;
        }
    }
}
