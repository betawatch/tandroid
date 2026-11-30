// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d37 extends x99 {
    public final /* synthetic */ e37 a;

    public d37(e37 e37Var) {
        this.a = e37Var;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        y99 layoutManager = recyclerView.getLayoutManager();
        f37 f37Var = this.a.j3;
        if (layoutManager != f37Var.d || (S = RecyclerView.S(view)) == 0 || f37Var.f.N()) {
            return;
        }
        if (f37Var.f.I() == null && f37Var.f.V == null) {
            rect.top = gl.M(2.0f);
        } else {
            S--;
            y27 y27Var = f37Var.d;
            y27Var.z1();
            if (S > y27Var.U) {
                rect.top = gl.M(2.0f);
            }
        }
        rect.right = f37Var.d.C1(S) ? 0 : gl.M(2.0f);
    }
}
