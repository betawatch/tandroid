// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class tu1 extends mc9 implements dcb {
    public final /* synthetic */ bw1 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu1(bw1 bw1Var, Context context, zv1 zv1Var) {
        super(context, zv1Var);
        this.f3 = bw1Var;
    }

    @Override // dcb
    public final void b(int[] iArr) {
        bw1 bw1Var = this.f3;
        iArr[0] = ((int) bw1Var.R9) - ol.M(4.0f);
        iArr[1] = dn9.f(3.0f, bw1Var.A0.getPaddingBottom(), bw1Var.A0.getMeasuredHeight());
    }
}
