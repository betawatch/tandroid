// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n2b extends v2b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ y2b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2b(y2b y2bVar, Context context, wqb wqbVar, boolean z, int i) {
        super(context, wqbVar);
        this.p0 = y2bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // v2b
    public final void e(int i) {
        long j = i;
        y2b y2bVar = this.p0;
        y2bVar.J0(j);
        c61 c61Var = y2bVar.w1;
        if (c61Var != null) {
            c61Var.i(h2b.Z0(false, nd6.a0(null, null, 2131744672, nd6.E(j, ',')), y2bVar.M1), true, true);
        }
        if (this.n0) {
            mb6 mb6Var = y2bVar.A1;
            mb6Var.g = j;
            y2bVar.B1.set(mb6Var);
            int i2 = this.o0;
            f(xh5.b(i2, i, 3), xh5.b(i2, i, 4), true);
        }
    }

    @Override // v2b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(xh5.b(i2, i, 3), xh5.b(i2, i, 4), true);
        }
    }
}
