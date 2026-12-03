// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class c08 extends sc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ e08 d;

    public c08(e08 e08Var, Context context) {
        this.d = e08Var;
        this.c = context;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        d08 d08Var = (d08) pd9Var.a;
        ViewGroup.LayoutParams layoutParams = d08Var.getLayoutParams();
        e08 e08Var = this.d;
        layoutParams.height = ((e08Var.getHeight() - e08Var.getPaddingTop()) - e08Var.getPaddingBottom()) / 2;
        ac8 ac8Var = e08Var.i3;
        if (ac8Var != null) {
            d08Var.a = ac8Var.b(i);
            d08Var.invalidate();
            d08Var.b = e08Var.h3 == i ? 1.0f : 0.0f;
            d08Var.invalidate();
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new wb9(new d08(this.d, this.c));
    }
}
