// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p64 extends zo9 {
    public final /* synthetic */ j94 a;

    public p64(j94 j94Var) {
        this.a = j94Var;
    }

    @Override // zo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        int U = RecyclerView.U(view);
        j94 j94Var = this.a;
        to9 adapter = j94Var.l0.getAdapter();
        o84 o84Var = j94Var.r0;
        if (adapter == o84Var && U == o84Var.M) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            o84Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = an.M(2.0f);
        p84 p84Var = j94Var.m0;
        o84Var.getClass();
        rect.right = p84Var.C1(U) ? 0 : an.M(2.0f);
    }
}
