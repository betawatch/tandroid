// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g77 extends jf9 {
    public final /* synthetic */ h77 a;

    public g77(h77 h77Var) {
        this.a = h77Var;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        int S;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        kf9 layoutManager = recyclerView.getLayoutManager();
        i77 i77Var = this.a.k3;
        if (layoutManager != i77Var.d || (S = RecyclerView.S(view)) == 0 || i77Var.f.N()) {
            return;
        }
        if (i77Var.f.I() == null && i77Var.f.V == null) {
            rect.top = am.M(2.0f);
        } else {
            S--;
            b77 b77Var = i77Var.d;
            b77Var.z1();
            if (S > b77Var.U) {
                rect.top = am.M(2.0f);
            }
        }
        rect.right = i77Var.d.C1(S) ? 0 : am.M(2.0f);
    }
}
