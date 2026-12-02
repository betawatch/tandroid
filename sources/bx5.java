// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bx5 extends m8 {
    public final /* synthetic */ ViewGroup o;
    public final /* synthetic */ hx5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx5(hx5 hx5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = hx5Var;
        this.o = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        hx5 hx5Var = this.p;
        hx5Var.w(viewGroup);
        Runnable runnable = hx5Var.p;
        if (runnable != null) {
            runnable.run();
            hx5Var.p = null;
        }
    }
}
