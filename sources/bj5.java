// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bj5 extends fp9 {
    public final /* synthetic */ yl5 a;

    public bj5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            tl5 tl5Var = this.a.H1;
            int i = tl5Var.K;
            if (U < i || U >= tl5Var.L) {
                return;
            }
            int i2 = U - i;
            int i3 = yl5.t5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = cn.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = cn.M(2.0f);
            } else {
                rect.left = cn.M(1.0f);
            }
        }
    }
}
