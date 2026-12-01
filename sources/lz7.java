// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lz7 extends bc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nz7 d;

    public lz7(nz7 nz7Var, Context context) {
        this.d = nz7Var;
        this.c = context;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        mz7 mz7Var = (mz7) yc9Var.a;
        ViewGroup.LayoutParams layoutParams = mz7Var.getLayoutParams();
        nz7 nz7Var = this.d;
        layoutParams.height = ((nz7Var.getHeight() - nz7Var.getPaddingTop()) - nz7Var.getPaddingBottom()) / 2;
        jb8 jb8Var = nz7Var.i3;
        if (jb8Var != null) {
            mz7Var.a = jb8Var.b(i);
            mz7Var.invalidate();
            mz7Var.b = nz7Var.h3 == i ? 1.0f : 0.0f;
            mz7Var.invalidate();
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new db9(new mz7(this.d, this.c));
    }
}
