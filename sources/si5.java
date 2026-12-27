// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class si5 extends zo9 {
    public final /* synthetic */ pl5 a;

    public si5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override // zo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            kl5 kl5Var = this.a.H1;
            int i = kl5Var.K;
            if (U < i || U >= kl5Var.L) {
                return;
            }
            int i2 = U - i;
            int i3 = pl5.t5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = an.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = an.M(2.0f);
            } else {
                rect.left = an.M(1.0f);
            }
        }
    }
}
