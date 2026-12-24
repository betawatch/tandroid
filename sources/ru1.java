// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class ru1 extends bi9 implements eib {
    public final /* synthetic */ zv1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru1(zv1 zv1Var, Context context, xv1 xv1Var) {
        super(context, xv1Var);
        this.f3 = zv1Var;
    }

    @Override // eib
    public final void b(int[] iArr) {
        zv1 zv1Var = this.f3;
        iArr[0] = ((int) zv1Var.T9) - bm.M(4.0f);
        iArr[1] = nu9.f(3.0f, zv1Var.B0.getPaddingBottom(), zv1Var.B0.getMeasuredHeight());
    }
}
