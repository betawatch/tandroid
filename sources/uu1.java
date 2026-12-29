// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class uu1 extends ch9 implements dgb {
    public final /* synthetic */ yv1 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu1(yv1 yv1Var, Context context, wv1 wv1Var) {
        super(context, wv1Var);
        this.i3 = yv1Var;
    }

    @Override // dgb
    public final void b(int[] iArr) {
        yv1 yv1Var = this.i3;
        iArr[0] = ((int) yv1Var.Y9) - nm.M(4.0f);
        iArr[1] = y69.f(3.0f, yv1Var.E0.getPaddingBottom(), yv1Var.E0.getMeasuredHeight());
    }
}
