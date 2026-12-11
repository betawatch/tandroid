// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nz5 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ uz5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz5(uz5 uz5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = uz5Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        uz5 uz5Var = this.q;
        uz5Var.w(viewGroup);
        Runnable runnable = uz5Var.p;
        if (runnable != null) {
            runnable.run();
            uz5Var.p = null;
        }
    }
}
