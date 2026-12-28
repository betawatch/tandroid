// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gu1 extends kq0 {
    public final /* synthetic */ ku1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(ku1 ku1Var, Context context, int i, wie wieVar) {
        super(i, wieVar, context);
        this.f = ku1Var;
    }

    @Override // kq0
    public final int getSideMenuWidth() {
        yv1 yv1Var = this.f.U;
        int i = yv1.Yd;
        return yv1Var.x7();
    }
}
