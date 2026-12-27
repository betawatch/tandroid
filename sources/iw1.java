// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class iw1 extends oo9 implements tpb {
    public final /* synthetic */ rx1 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw1(rx1 rx1Var, Context context, px1 px1Var) {
        super(context, px1Var);
        this.i3 = rx1Var;
    }

    @Override // tpb
    public final void b(int[] iArr) {
        rx1 rx1Var = this.i3;
        iArr[0] = ((int) rx1Var.Y9) - an.M(4.0f);
        iArr[1] = de9.f(3.0f, rx1Var.E0.getPaddingBottom(), rx1Var.E0.getMeasuredHeight());
    }
}
