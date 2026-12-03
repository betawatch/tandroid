// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class b08 extends rc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ d08 d;

    public b08(d08 d08Var, Context context) {
        this.d = d08Var;
        this.c = context;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        c08 c08Var = (c08) od9Var.a;
        ViewGroup.LayoutParams layoutParams = c08Var.getLayoutParams();
        d08 d08Var = this.d;
        layoutParams.height = ((d08Var.getHeight() - d08Var.getPaddingTop()) - d08Var.getPaddingBottom()) / 2;
        zb8 zb8Var = d08Var.i3;
        if (zb8Var != null) {
            c08Var.a = zb8Var.b(i);
            c08Var.invalidate();
            c08Var.b = d08Var.h3 == i ? 1.0f : 0.0f;
            c08Var.invalidate();
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        return new vb9(new c08(this.d, this.c));
    }
}
