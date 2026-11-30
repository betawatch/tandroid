// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b04 extends x99 {
    public final /* synthetic */ x24 a;

    public b04(x24 x24Var) {
        this.a = x24Var;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        int S = RecyclerView.S(view);
        x24 x24Var = this.a;
        r99 adapter = x24Var.i0.getAdapter();
        c24 c24Var = x24Var.o0;
        if (adapter == c24Var && S == c24Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            c24Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = gl.M(2.0f);
        d24 d24Var = x24Var.j0;
        c24Var.getClass();
        rect.right = d24Var.C1(S) ? 0 : gl.M(2.0f);
    }
}
