// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o64 extends ao9 {
    public final /* synthetic */ i94 a;

    public o64(i94 i94Var) {
        this.a = i94Var;
    }

    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
        int U = RecyclerView.U(view);
        i94 i94Var = this.a;
        un9 adapter = i94Var.l0.getAdapter();
        n84 n84Var = i94Var.r0;
        if (adapter == n84Var && U == n84Var.M) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            n84Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = an.M(2.0f);
        o84 o84Var = i94Var.m0;
        n84Var.getClass();
        rect.right = o84Var.C1(U) ? 0 : an.M(2.0f);
    }
}
