// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class na9 extends ee9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za9 b;

    public /* synthetic */ na9(za9 za9Var, byte b) {
        this.a = b;
        this.b = za9Var;
    }

    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        byte b = this.a;
        za9 za9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, re9Var);
                if (!za9Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = pl.M(6.0f);
                    }
                    rect.right = pl.M(4.0f);
                    if (S == za9Var.b0.b() - 1) {
                        if ((!za9Var.V.isEmpty() && !kh7.s1(za9Var.K).N3()) || za9Var.n()) {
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
                if (S2 == za9Var.b0.b() - 1) {
                    rect.right = pl.M(8.0f);
                    break;
                }
                break;
        }
    }
}
