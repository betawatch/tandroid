// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f87 extends pg9 {
    public final /* synthetic */ g87 a;

    public f87(g87 g87Var) {
        this.a = g87Var;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        int T;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        qg9 layoutManager = recyclerView.getLayoutManager();
        h87 h87Var = this.a.k3;
        if (layoutManager != h87Var.d || (T = RecyclerView.T(view)) == 0 || h87Var.f.N()) {
            return;
        }
        if (h87Var.f.I() == null && h87Var.f.V == null) {
            rect.top = bm.M(2.0f);
        } else {
            T--;
            a87 a87Var = h87Var.d;
            a87Var.z1();
            if (T > a87Var.U) {
                rect.top = bm.M(2.0f);
            }
        }
        rect.right = h87Var.d.C1(T) ? 0 : bm.M(2.0f);
    }
}
