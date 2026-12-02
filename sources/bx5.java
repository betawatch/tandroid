// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
