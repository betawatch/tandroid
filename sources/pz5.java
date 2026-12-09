// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pz5 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ wz5 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz5(wz5 wz5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = wz5Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        wz5 wz5Var = this.q;
        wz5Var.w(viewGroup);
        Runnable runnable = wz5Var.p;
        if (runnable != null) {
            runnable.run();
            wz5Var.p = null;
        }
    }
}
