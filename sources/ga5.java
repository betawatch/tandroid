// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ga5 extends yc9 {
    public final /* synthetic */ dd5 a;

    public ga5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            yc5 yc5Var = this.a.E1;
            int i = yc5Var.H;
            if (S < i || S >= yc5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = dd5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = ol.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = ol.M(2.0f);
            } else {
                rect.left = ol.M(1.0f);
            }
        }
    }
}
