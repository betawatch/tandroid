// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i56 extends v04 {
    public final /* synthetic */ t56 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i56(t56 t56Var, Context context, u46 u46Var) {
        super(u46Var, context, false, false);
        this.C1 = t56Var;
    }

    @Override // v04
    public final boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        vd1 vd1Var = this.C1.E1;
        return vd1Var != null && vd1Var.c();
    }
}
