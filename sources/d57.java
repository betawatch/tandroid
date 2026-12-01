// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d57 extends ic9 {
    public final /* synthetic */ e57 a;

    public d57(e57 e57Var) {
        this.a = e57Var;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        kc9 layoutManager = recyclerView.getLayoutManager();
        f57 f57Var = this.a.j3;
        if (layoutManager != f57Var.d || (S = RecyclerView.S(view)) == 0 || f57Var.f.N()) {
            return;
        }
        if (f57Var.f.I() == null && f57Var.f.V == null) {
            rect.top = gl.M(2.0f);
        } else {
            S--;
            y47 y47Var = f57Var.d;
            y47Var.z1();
            if (S > y47Var.U) {
                rect.top = gl.M(2.0f);
            }
        }
        rect.right = f57Var.d.C1(S) ? 0 : gl.M(2.0f);
    }
}
