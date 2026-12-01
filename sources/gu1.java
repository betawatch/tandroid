// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
