// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g85 extends ga9 {
    public final /* synthetic */ db5 a;

    public g85(db5 db5Var) {
        this.a = db5Var;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            ya5 ya5Var = this.a.I1;
            int i = ya5Var.H;
            if (S < i || S >= ya5Var.I) {
                return;
            }
            int i2 = S - i;
            int i3 = db5.u5 ? 6 : 2;
            int i4 = i2 % i3;
            if (i4 == 0) {
                rect.right = hm.L(2.0f);
            } else if (i4 == i3 - 1) {
                rect.left = hm.L(2.0f);
            } else {
                rect.left = hm.L(1.0f);
            }
        }
    }
}
