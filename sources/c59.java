// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c59 extends j89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o59 b;

    public /* synthetic */ c59(o59 o59Var, byte b) {
        this.a = b;
        this.b = o59Var;
    }

    @Override // j89
    public final void d(Rect rect, View view, RecyclerView recyclerView, w89 w89Var) {
        byte b = this.a;
        o59 o59Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, w89Var);
                if (!o59Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = pm.M(6.0f);
                    }
                    rect.right = pm.M(4.0f);
                    if (U == o59Var.e0.b() - 1) {
                        if ((!o59Var.b0.isEmpty() && !rd7.w1(o59Var.N).R3()) || o59Var.n()) {
                            rect.right = pm.M(2.0f);
                            break;
                        } else {
                            rect.right = pm.M(6.0f);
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
                    rect.left = pm.M(8.0f);
                }
                if (U2 == o59Var.e0.b() - 1) {
                    rect.right = pm.M(8.0f);
                    break;
                }
                break;
        }
    }
}
