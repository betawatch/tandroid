// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k5b extends s5b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ v5b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5b(v5b v5bVar, Context context, rtb rtbVar, boolean z, int i) {
        super(context, rtbVar);
        this.p0 = v5bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // s5b
    public final void e(int i) {
        long j = i;
        v5b v5bVar = this.p0;
        v5bVar.D0(j);
        a61 a61Var = v5bVar.s1;
        if (a61Var != null) {
            a61Var.i(e5b.Z0(false, of6.a0(null, null, 2131744690, of6.E(j, ',')), v5bVar.I1), true, true);
        }
        if (this.n0) {
            md6 md6Var = v5bVar.w1;
            md6Var.g = j;
            v5bVar.x1.set(md6Var);
            int i2 = this.o0;
            f(xj5.b(i2, i, 3), xj5.b(i2, i, 4), true);
        }
    }

    @Override // s5b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(xj5.b(i2, i, 3), xj5.b(i2, i, 4), true);
        }
    }
}
