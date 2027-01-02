// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b04 extends j89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d24 b;

    public /* synthetic */ b04(d24 d24Var, byte b) {
        this.a = b;
        this.b = d24Var;
    }

    @Override // j89
    public final void d(Rect rect, View view, RecyclerView recyclerView, w89 w89Var) {
        byte b = this.a;
        d24 d24Var = this.b;
        switch (b) {
            case 0:
                int U = RecyclerView.U(view);
                d89 adapter = d24Var.l0.getAdapter();
                m14 m14Var = d24Var.r0;
                if (adapter != m14Var || U != m14Var.M) {
                    if (U == 0) {
                        m14Var.getClass();
                    }
                    rect.left = 0;
                    rect.bottom = 0;
                    rect.top = pm.M(2.0f);
                    ax3 ax3Var = d24Var.m0;
                    m14Var.getClass();
                    rect.right = ax3Var.C1(U) ? 0 : pm.M(2.0f);
                    break;
                } else {
                    rect.set(0, 0, 0, 0);
                    break;
                }
            default:
                w04 w04Var = d24Var.T;
                if (!(view instanceof n1b)) {
                    if (!(view instanceof a89) && !(view instanceof b14)) {
                        if (view instanceof vf0) {
                            rect.bottom = pm.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -w04Var.getPaddingLeft();
                        rect.right = -w04Var.getPaddingRight();
                        if (view instanceof b14) {
                            rect.top = pm.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = pm.M(5.0f);
                    rect.right = pm.M(5.0f);
                    if (RecyclerView.U(view) + 1 > d24Var.V.I && !yhf.h(d24Var.g1).p() && !d24Var.Y0) {
                        rect.top = pm.M(10.0f);
                        break;
                    }
                }
                break;
        }
    }
}
