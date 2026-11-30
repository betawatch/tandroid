// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ut1 extends ra9 implements fab {
    public final /* synthetic */ cv1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut1(cv1 cv1Var, Context context, av1 av1Var) {
        super(context, av1Var);
        this.f3 = cv1Var;
    }

    @Override // fab
    public final void b(int[] iArr) {
        cv1 cv1Var = this.f3;
        iArr[0] = ((int) cv1Var.R9) - hl.M(4.0f);
        iArr[1] = jl9.f(3.0f, cv1Var.A0.getPaddingBottom(), cv1Var.A0.getMeasuredHeight());
    }
}
