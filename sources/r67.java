// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r67 extends ec2 {
    public final /* synthetic */ jr Md;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r67(jr jrVar, Context context, int i, vy6 vy6Var, kqb kqbVar) {
        super(context, i, false, vy6Var, kqbVar);
        this.Md = jrVar;
    }

    @Override // ec2, jf0, android.view.View, xob
    public final void invalidate() {
        super.invalidate();
        ((t67) this.Md.d).f.invalidate();
    }

    @Override // ec2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        t67 t67Var = (t67) this.Md.d;
        int i5 = t67.e0;
        t67Var.h(this);
    }

    @Override // ec2
    public final void z3(y57 y57Var, t57 t57Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(y57Var, t57Var, z, z2, z3, z4);
        t67 t67Var = (t67) this.Md.d;
        int i = t67.e0;
        t67Var.h(this);
    }

    @Override // ec2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((t67) this.Md.d).f.invalidate();
    }
}
