// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class tu1 extends kf9 implements jeb {
    public final /* synthetic */ yv1 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu1(yv1 yv1Var, Context context, wv1 wv1Var) {
        super(context, wv1Var);
        this.i3 = yv1Var;
    }

    @Override // jeb
    public final void b(int[] iArr) {
        yv1 yv1Var = this.i3;
        iArr[0] = ((int) yv1Var.Y9) - nm.M(4.0f);
        iArr[1] = g59.f(3.0f, yv1Var.E0.getPaddingBottom(), yv1Var.E0.getMeasuredHeight());
    }
}
