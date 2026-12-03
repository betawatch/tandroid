// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class uu1 extends mc9 implements dcb {
    public final /* synthetic */ cw1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu1(cw1 cw1Var, Context context, aw1 aw1Var) {
        super(context, aw1Var);
        this.f3 = cw1Var;
    }

    @Override // dcb
    public final void b(int[] iArr) {
        cw1 cw1Var = this.f3;
        iArr[0] = ((int) cw1Var.R9) - pl.M(4.0f);
        iArr[1] = ep9.f(3.0f, cw1Var.A0.getPaddingBottom(), cw1Var.A0.getMeasuredHeight());
    }
}
