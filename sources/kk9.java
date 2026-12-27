// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kk9 extends ao9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk9 b;

    public /* synthetic */ kk9(wk9 wk9Var, byte b) {
        this.a = b;
        this.b = wk9Var;
    }

    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
        byte b = this.a;
        wk9 wk9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, no9Var);
                if (!wk9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = an.M(6.0f);
                    }
                    rect.right = an.M(4.0f);
                    if (U == wk9Var.e0.b() - 1) {
                        if ((!wk9Var.b0.isEmpty() && !wp7.w1(wk9Var.N).T3()) || wk9Var.n()) {
                            rect.right = an.M(2.0f);
                            break;
                        } else {
                            rect.right = an.M(6.0f);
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
                int U2 = RecyclerView.U(view);
                if (U2 == 0) {
                    rect.left = an.M(8.0f);
                }
                if (U2 == wk9Var.e0.b() - 1) {
                    rect.right = an.M(8.0f);
                    break;
                }
                break;
        }
    }
}
