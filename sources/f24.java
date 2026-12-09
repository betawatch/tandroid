// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f24 extends sf9 {
    public final /* synthetic */ a54 a;

    public f24(a54 a54Var) {
        this.a = a54Var;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        int S = RecyclerView.S(view);
        a54 a54Var = this.a;
        mf9 adapter = a54Var.i0.getAdapter();
        f44 f44Var = a54Var.o0;
        if (adapter == f44Var && S == f44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            f44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = bm.M(2.0f);
        g44 g44Var = a54Var.j0;
        f44Var.getClass();
        rect.right = g44Var.C1(S) ? 0 : bm.M(2.0f);
    }
}
