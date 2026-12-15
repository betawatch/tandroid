// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m06 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ t06 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m06(t06 t06Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = t06Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        t06 t06Var = this.q;
        t06Var.w(viewGroup);
        Runnable runnable = t06Var.p;
        if (runnable != null) {
            runnable.run();
            t06Var.p = null;
        }
    }
}
