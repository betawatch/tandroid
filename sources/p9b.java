// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class p9b extends x9b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ aab p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9b(aab aabVar, Context context, yxb yxbVar, boolean z, int i) {
        super(context, yxbVar);
        this.p0 = aabVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // x9b
    public final void e(int i) {
        long j = i;
        aab aabVar = this.p0;
        aabVar.D0(j);
        o61 o61Var = aabVar.s1;
        if (o61Var != null) {
            o61Var.i(j9b.a1(false, hi6.a0(null, null, 2131744607, hi6.E(j, ',')), aabVar.I1), true, true);
        }
        if (this.n0) {
            fg6 fg6Var = aabVar.w1;
            fg6Var.g = j;
            aabVar.x1.set(fg6Var);
            int i2 = this.o0;
            f(nm5.b(i2, i, 3), nm5.b(i2, i, 4), true);
        }
    }

    @Override // x9b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(nm5.b(i2, i, 3), nm5.b(i2, i, 4), true);
        }
    }
}
