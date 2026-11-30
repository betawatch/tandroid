// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d69 extends x99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q69 b;

    public /* synthetic */ d69(q69 q69Var, byte b) {
        this.a = b;
        this.b = q69Var;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        byte b = this.a;
        q69 q69Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, ka9Var);
                if (!q69Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = gl.M(6.0f);
                    }
                    rect.right = gl.M(4.0f);
                    if (S == q69Var.b0.b() - 1) {
                        if ((!q69Var.V.isEmpty() && !ce7.s1(q69Var.K).M3()) || q69Var.n()) {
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
                if (S2 == q69Var.b0.b() - 1) {
                    rect.right = gl.M(8.0f);
                    break;
                }
                break;
        }
    }
}
