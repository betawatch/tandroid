// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class a14 extends ic9 {
    public final /* synthetic */ w34 a;

    public a14(w34 w34Var) {
        this.a = w34Var;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        int S = RecyclerView.S(view);
        w34 w34Var = this.a;
        cc9 adapter = w34Var.i0.getAdapter();
        b34 b34Var = w34Var.o0;
        if (adapter == b34Var && S == b34Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            b34Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = gl.M(2.0f);
        c34 c34Var = w34Var.j0;
        b34Var.getClass();
        rect.right = c34Var.C1(S) ? 0 : gl.M(2.0f);
    }
}
