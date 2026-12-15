// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h87 extends rg9 {
    public final /* synthetic */ i87 a;

    public h87(i87 i87Var) {
        this.a = i87Var;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        int T;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        sg9 layoutManager = recyclerView.getLayoutManager();
        j87 j87Var = this.a.k3;
        if (layoutManager != j87Var.d || (T = RecyclerView.T(view)) == 0 || j87Var.f.N()) {
            return;
        }
        if (j87Var.f.I() == null && j87Var.f.V == null) {
            rect.top = bm.M(2.0f);
        } else {
            T--;
            c87 c87Var = j87Var.d;
            c87Var.z1();
            if (T > c87Var.U) {
                rect.top = bm.M(2.0f);
            }
        }
        rect.right = j87Var.d.C1(T) ? 0 : bm.M(2.0f);
    }
}
