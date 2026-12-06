// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a24 extends oe9 {
    public final /* synthetic */ w44 a;

    public a24(w44 w44Var) {
        this.a = w44Var;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        int S = RecyclerView.S(view);
        w44 w44Var = this.a;
        ie9 adapter = w44Var.i0.getAdapter();
        b44 b44Var = w44Var.o0;
        if (adapter == b44Var && S == b44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            b44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = ul.M(2.0f);
        c44 c44Var = w44Var.j0;
        b44Var.getClass();
        rect.right = c44Var.C1(S) ? 0 : ul.M(2.0f);
    }
}
