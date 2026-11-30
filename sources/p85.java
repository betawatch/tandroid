// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p85 extends db9 {
    public final /* synthetic */ lb5 a;

    public p85(lb5 lb5Var) {
        this.a = lb5Var;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            gb5 gb5Var = this.a.I1;
            int i = gb5Var.H;
            if (S < i || S >= gb5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = lb5.u5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = hl.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = hl.M(2.0f);
            } else {
                rect.left = hl.M(1.0f);
            }
        }
    }
}
