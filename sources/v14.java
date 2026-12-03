// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v14 extends yc9 {
    public final /* synthetic */ r44 a;

    public v14(r44 r44Var) {
        this.a = r44Var;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        int S = RecyclerView.S(view);
        r44 r44Var = this.a;
        rc9 adapter = r44Var.i0.getAdapter();
        w34 w34Var = r44Var.o0;
        if (adapter == w34Var && S == w34Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            w34Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = ol.M(2.0f);
        x34 x34Var = r44Var.j0;
        w34Var.getClass();
        rect.right = x34Var.C1(S) ? 0 : ol.M(2.0f);
    }
}
