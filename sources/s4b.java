// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class s4b extends a5b {
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ d5b p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4b(d5b d5bVar, Context context, atb atbVar, boolean z, int i) {
        super(context, atbVar);
        this.p0 = d5bVar;
        this.n0 = z;
        this.o0 = i;
    }

    @Override // a5b
    public final void e(int i) {
        long j = i;
        d5b d5bVar = this.p0;
        d5bVar.D0(j);
        o51 o51Var = d5bVar.s1;
        if (o51Var != null) {
            o51Var.i(m4b.Z0(false, ue6.a0(null, null, 2131744691, ue6.E(j, ',')), d5bVar.I1), true, true);
        }
        if (this.n0) {
            sc6 sc6Var = d5bVar.w1;
            sc6Var.g = j;
            d5bVar.x1.set(sc6Var);
            int i2 = this.o0;
            f(dj5.b(i2, i, 3), dj5.b(i2, i, 4), true);
        }
    }

    @Override // a5b
    public final void setValue(int i) {
        super.setValue(i);
        if (this.n0) {
            int i2 = this.o0;
            f(dj5.b(i2, i, 3), dj5.b(i2, i, 4), true);
        }
    }
}
