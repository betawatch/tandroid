// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o54 extends mn9 {
    public final /* synthetic */ i84 a;

    public o54(i84 i84Var) {
        this.a = i84Var;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        int U = RecyclerView.U(view);
        i84 i84Var = this.a;
        gn9 adapter = i84Var.l0.getAdapter();
        n74 n74Var = i84Var.r0;
        if (adapter == n74Var && U == n74Var.M) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (U == 0) {
            n74Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = cm.M(2.0f);
        o74 o74Var = i84Var.m0;
        n74Var.getClass();
        rect.right = o74Var.C1(U) ? 0 : cm.M(2.0f);
    }
}
