// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rs1 extends fw1 {
    public final /* synthetic */ zv1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(zv1 zv1Var, Context context, wqb wqbVar, kr1 kr1Var, lm0 lm0Var) {
        super(context, wqbVar, kr1Var, lm0Var);
        this.N = zv1Var;
    }

    @Override // fw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Ad.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
