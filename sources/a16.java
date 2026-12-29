// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a16 extends m8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ h16 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a16(h16 h16Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = h16Var;
        this.p = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        h16 h16Var = this.q;
        h16Var.w(viewGroup);
        Runnable runnable = h16Var.p;
        if (runnable != null) {
            runnable.run();
            h16Var.p = null;
        }
    }
}
