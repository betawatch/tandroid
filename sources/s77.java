// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s77 extends sf9 {
    public final /* synthetic */ t77 a;

    public s77(t77 t77Var) {
        this.a = t77Var;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        tf9 layoutManager = recyclerView.getLayoutManager();
        u77 u77Var = this.a.k3;
        if (layoutManager != u77Var.d || (S = RecyclerView.S(view)) == 0 || u77Var.f.N()) {
            return;
        }
        if (u77Var.f.I() == null && u77Var.f.V == null) {
            rect.top = bm.M(2.0f);
        } else {
            S--;
            n77 n77Var = u77Var.d;
            n77Var.z1();
            if (S > n77Var.U) {
                rect.top = bm.M(2.0f);
            }
        }
        rect.right = u77Var.d.C1(S) ? 0 : bm.M(2.0f);
    }
}
