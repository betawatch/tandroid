// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ly5 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ sy5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly5(sy5 sy5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = sy5Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        sy5 sy5Var = this.q;
        sy5Var.w(viewGroup);
        Runnable runnable = sy5Var.p;
        if (runnable != null) {
            runnable.run();
            sy5Var.p = null;
        }
    }
}
