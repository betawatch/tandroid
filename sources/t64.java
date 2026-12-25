// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t64 extends fo9 {
    public final /* synthetic */ n94 a;

    public t64(n94 n94Var) {
        this.a = n94Var;
    }

    @Override // fo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        int U = RecyclerView.U(view);
        n94 n94Var = this.a;
        zn9 adapter = n94Var.l0.getAdapter();
        s84 s84Var = n94Var.r0;
        if (adapter == s84Var && U == s84Var.M) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            s84Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = cn.M(2.0f);
        t84 t84Var = n94Var.m0;
        s84Var.getClass();
        rect.right = t84Var.C1(U) ? 0 : cn.M(2.0f);
    }
}
