// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kf7 extends fp9 {
    public final /* synthetic */ lf7 a;

    public kf7(lf7 lf7Var) {
        this.a = lf7Var;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int U;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        gp9 layoutManager = recyclerView.getLayoutManager();
        mf7 mf7Var = this.a.m3;
        if (layoutManager != mf7Var.d || (U = RecyclerView.U(view)) == 0 || mf7Var.f.N()) {
            return;
        }
        if (mf7Var.f.I() == null && mf7Var.f.Y == null) {
            rect.top = cn.M(2.0f);
        } else {
            U--;
            ff7 ff7Var = mf7Var.d;
            ff7Var.z1();
            if (U > ff7Var.U) {
                rect.top = cn.M(2.0f);
            }
        }
        rect.right = mf7Var.d.C1(U) ? 0 : cn.M(2.0f);
    }
}
