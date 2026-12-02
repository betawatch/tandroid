// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a14 extends ic9 {
    public final /* synthetic */ w34 a;

    public a14(w34 w34Var) {
        this.a = w34Var;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        int S = RecyclerView.S(view);
        w34 w34Var = this.a;
        cc9 adapter = w34Var.i0.getAdapter();
        b34 b34Var = w34Var.o0;
        if (adapter == b34Var && S == b34Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            b34Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = gl.M(2.0f);
        c34 c34Var = w34Var.j0;
        b34Var.getClass();
        rect.right = c34Var.C1(S) ? 0 : gl.M(2.0f);
    }
}
