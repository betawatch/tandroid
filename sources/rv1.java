// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class rv1 extends bn9 implements bob {
    public final /* synthetic */ zw1 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv1(zw1 zw1Var, Context context, xw1 xw1Var) {
        super(context, xw1Var);
        this.j3 = zw1Var;
    }

    @Override // bob
    public final void b(int[] iArr) {
        zw1 zw1Var = this.j3;
        iArr[0] = ((int) zw1Var.V9) - cm.M(4.0f);
        iArr[1] = le9.g(3.0f, zw1Var.D0.getPaddingBottom(), zw1Var.D0.getMeasuredHeight());
    }
}
