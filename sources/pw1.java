// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class pw1 extends uo9 implements aqb {
    public final /* synthetic */ yx1 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw1(yx1 yx1Var, Context context, wx1 wx1Var) {
        super(context, wx1Var);
        this.i3 = yx1Var;
    }

    @Override // aqb
    public final void b(int[] iArr) {
        yx1 yx1Var = this.i3;
        iArr[0] = ((int) yx1Var.X9) - cn.M(4.0f);
        iArr[1] = dg9.f(3.0f, yx1Var.E0.getPaddingBottom(), yx1Var.E0.getMeasuredHeight());
    }
}
