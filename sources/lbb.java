// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class lbb extends tbb {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ wbb p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lbb(wbb wbbVar, Context context, k0c k0cVar, boolean z, int i) {
        super(context, k0cVar);
        this.p0 = wbbVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // tbb
    public final void e(int i) {
        long j = i;
        wbb wbbVar = this.p0;
        wbbVar.E0(j);
        l61 l61Var = wbbVar.s1;
        if (l61Var != null) {
            l61Var.i(fbb.a1(false, wi6.a0(null, null, 2131744528, wi6.E(j, ',')), wbbVar.I1), true, true);
        }
        if (this.n0) {
            ug6 ug6Var = wbbVar.w1;
            ug6Var.g = j;
            wbbVar.x1.set(ug6Var);
            int i2 = this.o0;
            f(bn5.b(i2, i, 3), bn5.b(i2, i, 4), true);
        }
    }

    @Override // tbb
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(bn5.b(i2, i, 3), bn5.b(i2, i, 4), true);
        }
    }
}
