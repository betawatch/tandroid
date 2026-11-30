// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e04 extends db9 {
    public final /* synthetic */ a34 a;

    public e04(a34 a34Var) {
        this.a = a34Var;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        int S = RecyclerView.S(view);
        a34 a34Var = this.a;
        xa9 adapter = a34Var.i0.getAdapter();
        f24 f24Var = a34Var.o0;
        if (adapter == f24Var && S == f24Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            f24Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = hl.M(2.0f);
        g24 g24Var = a34Var.j0;
        f24Var.getClass();
        rect.right = g24Var.C1(S) ? 0 : hl.M(2.0f);
    }
}
