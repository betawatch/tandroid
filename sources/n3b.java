// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n3b extends v3b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ y3b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3b(y3b y3bVar, Context context, trb trbVar, boolean z, int i) {
        super(context, trbVar);
        this.p0 = y3bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // v3b
    public final void e(int i) {
        long j = i;
        y3b y3bVar = this.p0;
        y3bVar.J0(j);
        d51 d51Var = y3bVar.w1;
        if (d51Var != null) {
            d51Var.i(h3b.Y0(false, xd6.a0(null, null, 2131744696, xd6.E(j, ',')), y3bVar.M1), true, true);
        }
        if (this.n0) {
            vb6 vb6Var = y3bVar.A1;
            vb6Var.g = j;
            y3bVar.B1.set(vb6Var);
            int i2 = this.o0;
            f(gi5.b(i2, i, 3), gi5.b(i2, i, 4), true);
        }
    }

    @Override // v3b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(gi5.b(i2, i, 3), gi5.b(i2, i, 4), true);
        }
    }
}
