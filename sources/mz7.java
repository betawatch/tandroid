// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mz7 extends cc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ oz7 d;

    public mz7(oz7 oz7Var, Context context) {
        this.d = oz7Var;
        this.c = context;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        nz7 nz7Var = (nz7) zc9Var.a;
        ViewGroup.LayoutParams layoutParams = nz7Var.getLayoutParams();
        oz7 oz7Var = this.d;
        layoutParams.height = ((oz7Var.getHeight() - oz7Var.getPaddingTop()) - oz7Var.getPaddingBottom()) / 2;
        kb8 kb8Var = oz7Var.i3;
        if (kb8Var != null) {
            nz7Var.a = kb8Var.b(i);
            nz7Var.invalidate();
            nz7Var.b = oz7Var.h3 == i ? 1.0f : 0.0f;
            nz7Var.invalidate();
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new eb9(new nz7(this.d, this.c));
    }
}
