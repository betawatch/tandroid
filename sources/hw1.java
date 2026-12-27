// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class hw1 extends pn9 implements tob {
    public final /* synthetic */ qx1 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw1(qx1 qx1Var, Context context, ox1 ox1Var) {
        super(context, ox1Var);
        this.i3 = qx1Var;
    }

    @Override // tob
    public final void b(int[] iArr) {
        qx1 qx1Var = this.i3;
        iArr[0] = ((int) qx1Var.Y9) - an.M(4.0f);
        iArr[1] = dd9.f(3.0f, qx1Var.E0.getPaddingBottom(), qx1Var.E0.getMeasuredHeight());
    }
}
