// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cx5 extends m8 {
    public final /* synthetic */ ViewGroup o;
    public final /* synthetic */ ix5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx5(ix5 ix5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = ix5Var;
        this.o = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        ix5 ix5Var = this.p;
        ix5Var.w(viewGroup);
        Runnable runnable = ix5Var.p;
        if (runnable != null) {
            runnable.run();
            ix5Var.p = null;
        }
    }
}
