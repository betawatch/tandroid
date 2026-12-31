// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class px5 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ wx5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px5(wx5 wx5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = wx5Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        wx5 wx5Var = this.q;
        wx5Var.w(viewGroup);
        Runnable runnable = wx5Var.p;
        if (runnable != null) {
            runnable.run();
            wx5Var.p = null;
        }
    }
}
