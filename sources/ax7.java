// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ax7 extends r99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ cx7 d;

    public ax7(cx7 cx7Var, Context context) {
        this.d = cx7Var;
        this.c = context;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        bx7 bx7Var = (bx7) na9Var.a;
        ViewGroup.LayoutParams layoutParams = bx7Var.getLayoutParams();
        cx7 cx7Var = this.d;
        layoutParams.height = ((cx7Var.getHeight() - cx7Var.getPaddingTop()) - cx7Var.getPaddingBottom()) / 2;
        y88 y88Var = cx7Var.i3;
        if (y88Var != null) {
            bx7Var.a = y88Var.b(i);
            bx7Var.invalidate();
            bx7Var.b = cx7Var.h3 == i ? 1.0f : 0.0f;
            bx7Var.invalidate();
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        return new v89(new bx7(this.d, this.c));
    }
}
