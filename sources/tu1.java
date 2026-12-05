// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class tu1 extends td9 implements sdb {
    public final /* synthetic */ bw1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu1(bw1 bw1Var, Context context, zv1 zv1Var) {
        super(context, zv1Var);
        this.f3 = bw1Var;
    }

    @Override // sdb
    public final void b(int[] iArr) {
        bw1 bw1Var = this.f3;
        iArr[0] = ((int) bw1Var.R9) - pl.M(4.0f);
        iArr[1] = io9.f(3.0f, bw1Var.A0.getPaddingBottom(), bw1Var.A0.getMeasuredHeight());
    }
}
