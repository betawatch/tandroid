// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e57 extends hc9 {
    public final /* synthetic */ f57 a;

    public e57(f57 f57Var) {
        this.a = f57Var;
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        jc9 layoutManager = recyclerView.getLayoutManager();
        g57 g57Var = this.a.j3;
        if (layoutManager != g57Var.d || (S = RecyclerView.S(view)) == 0 || g57Var.f.N()) {
            return;
        }
        if (g57Var.f.I() == null && g57Var.f.V == null) {
            rect.top = gl.M(2.0f);
        } else {
            S--;
            z47 z47Var = g57Var.d;
            z47Var.z1();
            if (S > z47Var.U) {
                rect.top = gl.M(2.0f);
            }
        }
        rect.right = g57Var.d.C1(S) ? 0 : gl.M(2.0f);
    }
}
