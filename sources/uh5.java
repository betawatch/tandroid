// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uh5 extends mn9 {
    public final /* synthetic */ rk5 a;

    public uh5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            mk5 mk5Var = this.a.H1;
            int i = mk5Var.K;
            if (U < i || U >= mk5Var.L) {
                return;
            }
            int i2 = U - i;
            int i3 = rk5.t5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = cm.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = cm.M(2.0f);
            } else {
                rect.left = cm.M(1.0f);
            }
        }
    }
}
