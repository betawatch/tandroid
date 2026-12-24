// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jjb extends rjb {
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ int r0;
    public final /* synthetic */ ujb s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jjb(ujb ujbVar, Context context, h8c h8cVar, boolean z, int i) {
        super(context, h8cVar);
        this.s0 = ujbVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override // rjb
    public final void e(int i) {
        long j = i;
        ujb ujbVar = this.s0;
        ujbVar.E0(j);
        f81 f81Var = ujbVar.v1;
        if (f81Var != null) {
            f81Var.i(djb.h1(false, xo6.a0(null, null, 2131744497, xo6.E(j, ',')), ujbVar.L1), true, true);
        }
        if (this.q0) {
            vm6 vm6Var = ujbVar.z1;
            vm6Var.g = j;
            ujbVar.A1.set(vm6Var);
            int i2 = this.r0;
            f(ps5.b(i2, i, 3), ps5.b(i2, i, 4), true);
        }
    }

    @Override // rjb
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(ps5.b(i2, i, 3), ps5.b(i2, i, 4), true);
        }
    }
}
