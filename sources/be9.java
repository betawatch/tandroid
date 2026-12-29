// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class be9 extends mh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne9 b;

    public /* synthetic */ be9(ne9 ne9Var, byte b) {
        this.a = b;
        this.b = ne9Var;
    }

    @Override // mh9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        byte b = this.a;
        ne9 ne9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, zh9Var);
                if (!ne9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = nm.M(6.0f);
                    }
                    rect.right = nm.M(4.0f);
                    if (U == ne9Var.e0.b() - 1) {
                        if ((!ne9Var.b0.isEmpty() && !mk7.w1(ne9Var.N).R3()) || ne9Var.n()) {
                            rect.right = nm.M(2.0f);
                            break;
                        } else {
                            rect.right = nm.M(6.0f);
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
                    rect.left = nm.M(8.0f);
                }
                if (U2 == ne9Var.e0.b() - 1) {
                    rect.right = nm.M(8.0f);
                    break;
                }
                break;
        }
    }
}
