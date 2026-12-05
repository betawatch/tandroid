// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i67 extends ee9 {
    public final /* synthetic */ j67 a;

    public i67(j67 j67Var) {
        this.a = j67Var;
    }

    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        fe9 layoutManager = recyclerView.getLayoutManager();
        k67 k67Var = this.a.j3;
        if (layoutManager != k67Var.d || (S = RecyclerView.S(view)) == 0 || k67Var.f.N()) {
            return;
        }
        if (k67Var.f.I() == null && k67Var.f.V == null) {
            rect.top = pl.M(2.0f);
        } else {
            S--;
            d67 d67Var = k67Var.d;
            d67Var.z1();
            if (S > d67Var.U) {
                rect.top = pl.M(2.0f);
            }
        }
        rect.right = k67Var.d.C1(S) ? 0 : pl.M(2.0f);
    }
}
