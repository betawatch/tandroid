// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class av5 extends m8 {
    public final /* synthetic */ ViewGroup o;
    public final /* synthetic */ gv5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av5(gv5 gv5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = gv5Var;
        this.o = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        gv5 gv5Var = this.p;
        gv5Var.w(viewGroup);
        Runnable runnable = gv5Var.p;
        if (runnable != null) {
            runnable.run();
            gv5Var.p = null;
        }
    }
}
