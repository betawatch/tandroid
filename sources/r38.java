// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r38 extends jg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ t38 d;

    public r38(t38 t38Var, Context context) {
        this.d = t38Var;
        this.c = context;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        s38 s38Var = (s38) fh9Var.a;
        ViewGroup.LayoutParams layoutParams = s38Var.getLayoutParams();
        t38 t38Var = this.d;
        layoutParams.height = ((t38Var.getHeight() - t38Var.getPaddingTop()) - t38Var.getPaddingBottom()) / 2;
        rf8 rf8Var = t38Var.j3;
        if (rf8Var != null) {
            s38Var.a = rf8Var.b(i);
            s38Var.invalidate();
            s38Var.b = t38Var.i3 == i ? 1.0f : 0.0f;
            s38Var.invalidate();
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new of9(new s38(this.d, this.c));
    }
}
