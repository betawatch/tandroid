// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class cv1 extends hf9 implements xeb {
    public final /* synthetic */ kw1 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv1(kw1 kw1Var, Context context, iw1 iw1Var) {
        super(context, iw1Var);
        this.g3 = kw1Var;
    }

    @Override // xeb
    public final void b(int[] iArr) {
        kw1 kw1Var = this.g3;
        iArr[0] = ((int) kw1Var.R9) - bm.M(4.0f);
        iArr[1] = op9.f(3.0f, kw1Var.A0.getPaddingBottom(), kw1Var.A0.getMeasuredHeight());
    }
}
