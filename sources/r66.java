// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r66 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ y66 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r66(y66 y66Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = y66Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        y66 y66Var = this.q;
        y66Var.w(viewGroup);
        Runnable runnable = y66Var.p;
        if (runnable != null) {
            runnable.run();
            y66Var.p = null;
        }
    }
}
