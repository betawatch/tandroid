// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t24 extends rg9 {
    public final /* synthetic */ p54 a;

    public t24(p54 p54Var) {
        this.a = p54Var;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        int T = RecyclerView.T(view);
        p54 p54Var = this.a;
        lg9 adapter = p54Var.i0.getAdapter();
        u44 u44Var = p54Var.o0;
        if (adapter == u44Var && T == u44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (T == 0) {
            u44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = bm.M(2.0f);
        v44 v44Var = p54Var.j0;
        u44Var.getClass();
        rect.right = v44Var.C1(T) ? 0 : bm.M(2.0f);
    }
}
