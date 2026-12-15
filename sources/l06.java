// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l06 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ s06 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l06(s06 s06Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = s06Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        s06 s06Var = this.q;
        s06Var.w(viewGroup);
        Runnable runnable = s06Var.p;
        if (runnable != null) {
            runnable.run();
            s06Var.p = null;
        }
    }
}
