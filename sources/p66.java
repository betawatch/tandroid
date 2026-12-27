// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p66 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ w66 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p66(w66 w66Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = w66Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        w66 w66Var = this.q;
        w66Var.w(viewGroup);
        Runnable runnable = w66Var.p;
        if (runnable != null) {
            runnable.run();
            w66Var.p = null;
        }
    }
}
