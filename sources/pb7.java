// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pb7 extends od2 {
    public final /* synthetic */ vs Ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb7(vs vsVar, Context context, int i, w37 w37Var, wie wieVar) {
        super(context, i, false, w37Var, wieVar);
        this.Ke = vsVar;
    }

    @Override // od2
    public final void N3(xa7 xa7Var, ra7 ra7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.N3(xa7Var, ra7Var, z, z2, z3, z4);
        qb7 qb7Var = (qb7) this.Ke.d;
        int i = qb7.h0;
        qb7Var.h(this);
    }

    @Override // od2, android.view.View, jhe
    public final void invalidate() {
        super.invalidate();
        ((qb7) this.Ke.d).f.invalidate();
    }

    @Override // od2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qb7 qb7Var = (qb7) this.Ke.d;
        int i5 = qb7.h0;
        qb7Var.h(this);
    }

    @Override // od2, android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((qb7) this.Ke.d).f.invalidate();
    }
}
