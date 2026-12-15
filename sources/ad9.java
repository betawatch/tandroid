// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ad9 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md9 b;

    public /* synthetic */ ad9(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        byte b = this.a;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, eh9Var);
                if (!md9Var.n()) {
                    int T = RecyclerView.T(view);
                    if (T == 0) {
                        rect.left = bm.M(6.0f);
                    }
                    rect.right = bm.M(4.0f);
                    if (T == md9Var.b0.b() - 1) {
                        if ((!md9Var.V.isEmpty() && !oj7.s1(md9Var.K).N3()) || md9Var.n()) {
                            rect.right = bm.M(2.0f);
                            break;
                        } else {
                            rect.right = bm.M(6.0f);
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
                int T2 = RecyclerView.T(view);
                if (T2 == 0) {
                    rect.left = bm.M(8.0f);
                }
                if (T2 == md9Var.b0.b() - 1) {
                    rect.right = bm.M(8.0f);
                    break;
                }
                break;
        }
    }
}
