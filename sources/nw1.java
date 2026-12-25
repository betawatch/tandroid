// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class nw1 extends un9 implements apb {
    public final /* synthetic */ wx1 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw1(wx1 wx1Var, Context context, ux1 ux1Var) {
        super(context, ux1Var);
        this.i3 = wx1Var;
    }

    @Override // apb
    public final void b(int[] iArr) {
        wx1 wx1Var = this.i3;
        iArr[0] = ((int) wx1Var.X9) - cn.M(4.0f);
        iArr[1] = hd9.f(3.0f, wx1Var.E0.getPaddingBottom(), wx1Var.E0.getMeasuredHeight());
    }
}
