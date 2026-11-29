// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k69 extends ga9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x69 b;

    public /* synthetic */ k69(x69 x69Var, byte b) {
        this.a = b;
        this.b = x69Var;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        byte b = this.a;
        x69 x69Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, ua9Var);
                if (!x69Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = hm.L(6.0f);
                    }
                    rect.right = hm.L(4.0f);
                    if (S == x69Var.b0.b() - 1) {
                        if ((!x69Var.V.isEmpty() && !ye7.t1(x69Var.K).N3()) || x69Var.n()) {
                            rect.right = hm.L(2.0f);
                            break;
                        } else {
                            rect.right = hm.L(6.0f);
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
                    rect.left = hm.L(8.0f);
                }
                if (S2 == x69Var.b0.b() - 1) {
                    rect.right = hm.L(8.0f);
                    break;
                }
                break;
        }
    }
}
