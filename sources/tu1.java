// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class tu1 extends lc9 implements ccb {
    public final /* synthetic */ bw1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu1(bw1 bw1Var, Context context, zv1 zv1Var) {
        super(context, zv1Var);
        this.f3 = bw1Var;
    }

    @Override // ccb
    public final void b(int[] iArr) {
        bw1 bw1Var = this.f3;
        iArr[0] = ((int) bw1Var.R9) - ol.M(4.0f);
        iArr[1] = cn9.f(3.0f, bw1Var.A0.getPaddingBottom(), bw1Var.A0.getMeasuredHeight());
    }
}
