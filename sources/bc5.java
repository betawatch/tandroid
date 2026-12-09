// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bc5 extends sf9 {
    public final /* synthetic */ xe5 a;

    public bc5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            se5 se5Var = this.a.E1;
            int i = se5Var.H;
            if (S < i || S >= se5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = xe5.q5 ? 6 : 2;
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
