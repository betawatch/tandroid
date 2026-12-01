// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u87 extends yc2 {
    public final /* synthetic */ ir Md;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u87(ir irVar, Context context, int i, v07 v07Var, ysb ysbVar) {
        super(context, i, false, v07Var, ysbVar);
        this.Md = irVar;
    }

    @Override // yc2, tf0, android.view.View
    public final void invalidate() {
        super.invalidate();
        ((w87) this.Md.d).f.invalidate();
    }

    @Override // yc2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        w87 w87Var = (w87) this.Md.d;
        int i5 = w87.e0;
        w87Var.h(this);
    }

    @Override // yc2
    public final void z3(a87 a87Var, v77 v77Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(a87Var, v77Var, z, z2, z3, z4);
        w87 w87Var = (w87) this.Md.d;
        int i = w87.e0;
        w87Var.h(this);
    }

    @Override // yc2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((w87) this.Md.d).f.invalidate();
    }
}
