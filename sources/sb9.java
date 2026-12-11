// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sb9 extends jf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec9 b;

    public /* synthetic */ sb9(ec9 ec9Var, byte b) {
        this.a = b;
        this.b = ec9Var;
    }

    @Override // jf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        byte b = this.a;
        ec9 ec9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, wf9Var);
                if (!ec9Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = am.M(6.0f);
                    }
                    rect.right = am.M(4.0f);
                    if (S == ec9Var.b0.b() - 1) {
                        if ((!ec9Var.V.isEmpty() && !li7.s1(ec9Var.K).N3()) || ec9Var.n()) {
                            rect.right = am.M(2.0f);
                            break;
                        } else {
                            rect.right = am.M(6.0f);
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
                    rect.left = am.M(8.0f);
                }
                if (S2 == ec9Var.b0.b() - 1) {
                    rect.right = am.M(8.0f);
                    break;
                }
                break;
        }
    }
}
