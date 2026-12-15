// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bd5 extends rg9 {
    public final /* synthetic */ xf5 a;

    public bd5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        int T = RecyclerView.T(view);
        if (T >= 0) {
            rect.setEmpty();
            sf5 sf5Var = this.a.E1;
            int i = sf5Var.H;
            if (T < i || T >= sf5Var.I) {
                return;
            }
            int i2 = T - i;
            int i3 = xf5.q5 ? 6 : 2;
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
