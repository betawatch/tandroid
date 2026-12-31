// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r14 extends bc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w34 b;

    public /* synthetic */ r14(w34 w34Var, byte b) {
        this.a = b;
        this.b = w34Var;
    }

    @Override // bc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, oc9 oc9Var) {
        byte b = this.a;
        w34 w34Var = this.b;
        switch (b) {
            case 0:
                int U = RecyclerView.U(view);
                vb9 adapter = w34Var.l0.getAdapter();
                e34 e34Var = w34Var.r0;
                if (adapter != e34Var || U != e34Var.M) {
                    if (U == 0) {
                        e34Var.getClass();
                    }
                    rect.left = 0;
                    rect.bottom = 0;
                    rect.top = pm.M(2.0f);
                    f34 f34Var = w34Var.m0;
                    e34Var.getClass();
                    rect.right = f34Var.C1(U) ? 0 : pm.M(2.0f);
                    break;
                } else {
                    rect.set(0, 0, 0, 0);
                    break;
                }
            default:
                n24 n24Var = w34Var.T;
                if (!(view instanceof n6b)) {
                    if (!(view instanceof rb9) && !(view instanceof s24)) {
                        if (view instanceof wf0) {
                            rect.bottom = pm.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -n24Var.getPaddingLeft();
                        rect.right = -n24Var.getPaddingRight();
                        if (view instanceof s24) {
                            rect.top = pm.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = pm.M(5.0f);
                    rect.right = pm.M(5.0f);
                    if (RecyclerView.U(view) + 1 > w34Var.V.I && !zhf.h(w34Var.g1).p() && !w34Var.Y0) {
                        rect.top = pm.M(10.0f);
                        break;
                    }
                }
                break;
        }
    }
}
