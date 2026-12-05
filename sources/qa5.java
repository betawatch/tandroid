// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qa5 extends ee9 {
    public final /* synthetic */ nd5 a;

    public qa5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            id5 id5Var = this.a.E1;
            int i = id5Var.H;
            if (S < i || S >= id5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = nd5.q5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = pl.M(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = pl.M(2.0f);
            } else {
                rect.left = pl.M(1.0f);
            }
        }
    }
}
