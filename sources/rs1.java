// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rs1 extends hw1 {
    public final /* synthetic */ bw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(bw1 bw1Var, Context context, hvb hvbVar, lr1 lr1Var, jm0 jm0Var) {
        super(context, hvbVar, lr1Var, jm0Var);
        this.N = bw1Var;
    }

    @Override // hw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Gd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
