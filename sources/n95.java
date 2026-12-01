// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n95 extends hc9 {
    public final /* synthetic */ jc5 a;

    public n95(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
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
