// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class gu1 extends ub9 implements kbb {
    public final /* synthetic */ ov1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(ov1 ov1Var, Context context, mv1 mv1Var) {
        super(context, mv1Var);
        this.f3 = ov1Var;
    }

    @Override // kbb
    public final void b(int[] iArr) {
        ov1 ov1Var = this.f3;
        iArr[0] = ((int) ov1Var.R9) - gl.M(4.0f);
        iArr[1] = nm9.f(3.0f, ov1Var.A0.getPaddingBottom(), ov1Var.A0.getMeasuredHeight());
    }
}
