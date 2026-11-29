// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class ru1 extends u99 implements g9b {
    public final /* synthetic */ zv1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru1(zv1 zv1Var, Context context, xv1 xv1Var) {
        super(context, xv1Var);
        this.f3 = zv1Var;
    }

    @Override // g9b
    public final void b(int[] iArr) {
        zv1 zv1Var = this.f3;
        iArr[0] = ((int) zv1Var.Q9) - hm.L(4.0f);
        iArr[1] = mk9.f(3.0f, zv1Var.A0.getPaddingBottom(), zv1Var.A0.getMeasuredHeight());
    }
}
