// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pk9 extends fo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl9 b;

    public /* synthetic */ pk9(bl9 bl9Var, byte b) {
        this.a = b;
        this.b = bl9Var;
    }

    @Override // fo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        byte b = this.a;
        bl9 bl9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, so9Var);
                if (!bl9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = cn.M(6.0f);
                    }
                    rect.right = cn.M(4.0f);
                    if (U == bl9Var.e0.b() - 1) {
                        if ((!bl9Var.b0.isEmpty() && !cq7.w1(bl9Var.N).S3()) || bl9Var.n()) {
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
                if (U2 == bl9Var.e0.b() - 1) {
                    rect.right = cn.M(8.0f);
                    break;
                }
                break;
        }
    }
}
