// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n89 extends ic9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a99 b;

    public /* synthetic */ n89(a99 a99Var, byte b) {
        this.a = b;
        this.b = a99Var;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        byte b = this.a;
        a99 a99Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, wc9Var);
                if (!a99Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = gl.M(6.0f);
                    }
                    rect.right = gl.M(4.0f);
                    if (S == a99Var.b0.b() - 1) {
                        if ((!a99Var.V.isEmpty() && !fg7.s1(a99Var.K).M3()) || a99Var.n()) {
                            rect.right = gl.M(2.0f);
                            break;
                        } else {
                            rect.right = gl.M(6.0f);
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
                    rect.left = gl.M(8.0f);
                }
                if (S2 == a99Var.b0.b() - 1) {
                    rect.right = gl.M(8.0f);
                    break;
                }
                break;
        }
    }
}
