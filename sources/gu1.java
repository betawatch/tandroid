// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class gu1 extends tb9 implements jbb {
    public final /* synthetic */ ov1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(ov1 ov1Var, Context context, mv1 mv1Var) {
        super(context, mv1Var);
        this.f3 = ov1Var;
    }

    @Override // jbb
    public final void b(int[] iArr) {
        ov1 ov1Var = this.f3;
        iArr[0] = ((int) ov1Var.R9) - gl.M(4.0f);
        iArr[1] = mm9.f(3.0f, ov1Var.A0.getPaddingBottom(), ov1Var.A0.getMeasuredHeight());
    }
}
