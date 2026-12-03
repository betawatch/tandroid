// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f99 extends zc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s99 b;

    public /* synthetic */ f99(s99 s99Var, byte b) {
        this.a = b;
        this.b = s99Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        byte b = this.a;
        s99 s99Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, md9Var);
                if (!s99Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = pl.M(6.0f);
                    }
                    rect.right = pl.M(4.0f);
                    if (S == s99Var.b0.b() - 1) {
                        if ((!s99Var.V.isEmpty() && !ah7.s1(s99Var.K).N3()) || s99Var.n()) {
                            rect.right = pl.M(2.0f);
                            break;
                        } else {
                            rect.right = pl.M(6.0f);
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
                    rect.left = pl.M(8.0f);
                }
                if (S2 == s99Var.b0.b() - 1) {
                    rect.right = pl.M(8.0f);
                    break;
                }
                break;
        }
    }
}
