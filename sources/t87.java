// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class t87 extends yc2 {
    public final /* synthetic */ ir Md;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t87(ir irVar, Context context, int i, u07 u07Var, atb atbVar) {
        super(context, i, false, u07Var, atbVar);
        this.Md = irVar;
    }

    @Override // yc2, tf0, android.view.View
    public final void invalidate() {
        super.invalidate();
        ((v87) this.Md.d).f.invalidate();
    }

    @Override // yc2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        v87 v87Var = (v87) this.Md.d;
        int i5 = v87.e0;
        v87Var.h(this);
    }

    @Override // yc2
    public final void z3(z77 z77Var, u77 u77Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(z77Var, u77Var, z, z2, z3, z4);
        v87 v87Var = (v87) this.Md.d;
        int i = v87.e0;
        v87Var.h(this);
    }

    @Override // yc2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((v87) this.Md.d).f.invalidate();
    }
}
