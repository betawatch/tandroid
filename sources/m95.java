// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class m95 extends ic9 {
    public final /* synthetic */ jc5 a;

    public m95(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            ec5 ec5Var = this.a.E1;
            int i = ec5Var.H;
            if (S < i || S >= ec5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = jc5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = gl.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = gl.M(2.0f);
            } else {
                rect.left = gl.M(1.0f);
            }
        }
    }
}
