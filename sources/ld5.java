// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ld5 extends mi9 {
    public final /* synthetic */ jg5 a;

    public ld5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override // mi9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            eg5 eg5Var = this.a.E1;
            int i = eg5Var.H;
            if (U < i || U >= eg5Var.I) {
                return;
            }
            int i2 = U - i;
            int i3 = jg5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = bm.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = bm.M(2.0f);
            } else {
                rect.left = bm.M(1.0f);
            }
        }
    }
}
