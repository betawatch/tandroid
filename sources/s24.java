// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s24 extends og9 {
    public final /* synthetic */ o54 a;

    public s24(o54 o54Var) {
        this.a = o54Var;
    }

    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        int T = RecyclerView.T(view);
        o54 o54Var = this.a;
        ig9 adapter = o54Var.i0.getAdapter();
        t44 t44Var = o54Var.o0;
        if (adapter == t44Var && T == t44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (T == 0) {
            t44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = bm.M(2.0f);
        u44 u44Var = o54Var.j0;
        t44Var.getClass();
        rect.right = u44Var.C1(T) ? 0 : bm.M(2.0f);
    }
}
