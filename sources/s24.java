// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class s24 extends mi9 {
    public final /* synthetic */ n54 a;

    public s24(n54 n54Var) {
        this.a = n54Var;
    }

    @Override // mi9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int U = RecyclerView.U(view);
        n54 n54Var = this.a;
        gi9 adapter = n54Var.i0.getAdapter();
        s44 s44Var = n54Var.o0;
        if (adapter == s44Var && U == s44Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            s44Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = bm.M(2.0f);
        t44 t44Var = n54Var.j0;
        s44Var.getClass();
        rect.right = t44Var.C1(U) ? 0 : bm.M(2.0f);
    }
}
