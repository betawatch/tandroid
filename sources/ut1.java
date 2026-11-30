// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ut1 extends l99 implements y8b {
    public final /* synthetic */ cv1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(cv1 cv1Var, Context context, av1 av1Var) {
        super(context, av1Var);
        this.f3 = cv1Var;
    }

    @Override // y8b
    public final void b(int[] iArr) {
        cv1 cv1Var = this.f3;
        iArr[0] = ((int) cv1Var.Q9) - gl.M(4.0f);
        iArr[1] = ck9.f(3.0f, cv1Var.A0.getPaddingBottom(), cv1Var.A0.getMeasuredHeight());
    }
}
