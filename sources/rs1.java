// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rs1 extends hw1 {
    public final /* synthetic */ bw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(bw1 bw1Var, Context context, rtb rtbVar, lr1 lr1Var, im0 im0Var) {
        super(context, rtbVar, lr1Var, im0Var);
        this.N = bw1Var;
    }

    @Override // hw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Bd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
