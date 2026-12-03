// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e99 extends yc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q99 b;

    public /* synthetic */ e99(q99 q99Var, byte b) {
        this.a = b;
        this.b = q99Var;
    }

    @Override // yc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        byte b = this.a;
        q99 q99Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, ld9Var);
                if (!q99Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = ol.M(6.0f);
                    }
                    rect.right = ol.M(4.0f);
                    if (S == q99Var.b0.b() - 1) {
                        if ((!q99Var.V.isEmpty() && !yg7.s1(q99Var.K).L3()) || q99Var.n()) {
                            rect.right = ol.M(2.0f);
                            break;
                        } else {
                            rect.right = ol.M(6.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = 0;
                    rect.right = 0;
                    break;
                }
                break;
            default:
                int S2 = RecyclerView.S(view);
                if (S2 == 0) {
                    rect.left = ol.M(8.0f);
                }
                if (S2 == q99Var.b0.b() - 1) {
                    rect.right = ol.M(8.0f);
                    break;
                }
                break;
        }
    }
}
