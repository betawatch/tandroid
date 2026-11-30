// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hy7 extends xa9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ jy7 d;

    public hy7(jy7 jy7Var, Context context) {
        this.d = jy7Var;
        this.c = context;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        iy7 iy7Var = (iy7) ub9Var.a;
        ViewGroup.LayoutParams layoutParams = iy7Var.getLayoutParams();
        jy7 jy7Var = this.d;
        layoutParams.height = ((jy7Var.getHeight() - jy7Var.getPaddingTop()) - jy7Var.getPaddingBottom()) / 2;
        fa8 fa8Var = jy7Var.i3;
        if (fa8Var != null) {
            iy7Var.a = fa8Var.b(i);
            iy7Var.invalidate();
            iy7Var.b = jy7Var.h3 == i ? 1.0f : 0.0f;
            iy7Var.invalidate();
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ba9(new iy7(this.d, this.c));
    }
}
