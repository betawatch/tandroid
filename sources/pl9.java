// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pl9 extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm9 b;

    public /* synthetic */ pl9(bm9 bm9Var, byte b) {
        this.a = b;
        this.b = bm9Var;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        byte b = this.a;
        bm9 bm9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, sp9Var);
                if (!bm9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = cn.M(6.0f);
                    }
                    rect.right = cn.M(4.0f);
                    if (U == bm9Var.e0.b() - 1) {
                        if ((!bm9Var.b0.isEmpty() && !pq7.v1(bm9Var.N).R3()) || bm9Var.n()) {
                            rect.right = cn.M(2.0f);
                            break;
                        } else {
                            rect.right = cn.M(6.0f);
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
                    rect.left = cn.M(8.0f);
                }
                if (U2 == bm9Var.e0.b() - 1) {
                    rect.right = cn.M(8.0f);
                    break;
                }
                break;
        }
    }
}
