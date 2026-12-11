// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d24 extends jf9 {
    public final /* synthetic */ y44 a;

    public d24(y44 y44Var) {
        this.a = y44Var;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        int S = RecyclerView.S(view);
        y44 y44Var = this.a;
        df9 adapter = y44Var.i0.getAdapter();
        d44 d44Var = y44Var.o0;
        if (adapter == d44Var && S == d44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            d44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = am.M(2.0f);
        e44 e44Var = y44Var.j0;
        d44Var.getClass();
        rect.right = e44Var.C1(S) ? 0 : am.M(2.0f);
    }
}
