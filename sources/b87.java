// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b87 extends lg9 {
    public final /* synthetic */ c87 a;

    public b87(c87 c87Var) {
        this.a = c87Var;
    }

    @Override // lg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        int T;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        mg9 layoutManager = recyclerView.getLayoutManager();
        d87 d87Var = this.a.k3;
        if (layoutManager != d87Var.d || (T = RecyclerView.T(view)) == 0 || d87Var.f.N()) {
            return;
        }
        if (d87Var.f.I() == null && d87Var.f.V == null) {
            rect.top = bm.M(2.0f);
        } else {
            T--;
            w77 w77Var = d87Var.d;
            w77Var.z1();
            if (T > w77Var.U) {
                rect.top = bm.M(2.0f);
            }
        }
        rect.right = d87Var.d.C1(T) ? 0 : bm.M(2.0f);
    }
}
