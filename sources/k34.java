// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k34 extends uf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t54 b;

    public /* synthetic */ k34(t54 t54Var, byte b) {
        this.a = b;
        this.b = t54Var;
    }

    @Override // uf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        byte b = this.a;
        t54 t54Var = this.b;
        switch (b) {
            case 0:
                int U = RecyclerView.U(view);
                of9 adapter = t54Var.l0.getAdapter();
                z44 z44Var = t54Var.r0;
                if (adapter != z44Var || U != z44Var.M) {
                    if (U == 0) {
                        z44Var.getClass();
                    }
                    rect.left = 0;
                    rect.bottom = 0;
                    rect.top = nm.M(2.0f);
                    a54 a54Var = t54Var.m0;
                    z44Var.getClass();
                    rect.right = a54Var.C1(U) ? 0 : nm.M(2.0f);
                    break;
                } else {
                    rect.set(0, 0, 0, 0);
                    break;
                }
            default:
                h44 h44Var = t54Var.T;
                if (!(view instanceof vbb)) {
                    if (!(view instanceof kf9) && !(view instanceof m44)) {
                        if (view instanceof cg0) {
                            rect.bottom = nm.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -h44Var.getPaddingLeft();
                        rect.right = -h44Var.getPaddingRight();
                        if (view instanceof m44) {
                            rect.top = nm.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = nm.M(5.0f);
                    rect.right = nm.M(5.0f);
                    if (RecyclerView.U(view) + 1 > t54Var.V.I && !b6f.h(t54Var.g1).p() && !t54Var.Y0) {
                        rect.top = nm.M(10.0f);
                        break;
                    }
                }
                break;
        }
    }
}
