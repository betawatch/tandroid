// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h2b extends p2b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ s2b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2b(s2b s2bVar, Context context, kqb kqbVar, boolean z, int i) {
        super(context, kqbVar);
        this.p0 = s2bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // p2b
    public final void e(int i) {
        long j = i;
        s2b s2bVar = this.p0;
        s2bVar.J0(j);
        d51 d51Var = s2bVar.w1;
        if (d51Var != null) {
            d51Var.i(b2b.Y0(false, sc6.a0(null, null, 2131744696, sc6.E(j, ',')), s2bVar.M1), true, true);
        }
        if (this.n0) {
            qa6 qa6Var = s2bVar.A1;
            qa6Var.g = j;
            s2bVar.B1.set(qa6Var);
            int i2 = this.o0;
            f(ch5.b(i2, i, 3), ch5.b(i2, i, 4), true);
        }
    }

    @Override // p2b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(ch5.b(i2, i, 3), ch5.b(i2, i, 4), true);
        }
    }
}
