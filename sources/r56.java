// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r56 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ y56 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r56(y56 y56Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = y56Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        y56 y56Var = this.q;
        y56Var.w(viewGroup);
        Runnable runnable = y56Var.p;
        if (runnable != null) {
            runnable.run();
            y56Var.p = null;
        }
    }
}
