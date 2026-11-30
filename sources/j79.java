// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j79 extends db9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w79 b;

    public /* synthetic */ j79(w79 w79Var, byte b) {
        this.a = b;
        this.b = w79Var;
    }

    @Override // db9
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        byte b = this.a;
        w79 w79Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, rb9Var);
                if (!w79Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = hl.M(6.0f);
                    }
                    rect.right = hl.M(4.0f);
                    if (S == w79Var.b0.b() - 1) {
                        if ((!w79Var.V.isEmpty() && !ef7.s1(w79Var.K).M3()) || w79Var.n()) {
                            rect.right = hl.M(2.0f);
                            break;
                        } else {
                            rect.right = hl.M(6.0f);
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
                    rect.left = hl.M(8.0f);
                }
                if (S2 == w79Var.b0.b() - 1) {
                    rect.right = hl.M(8.0f);
                    break;
                }
                break;
        }
    }
}
