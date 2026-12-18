// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lhb extends thb {
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ int r0;
    public final /* synthetic */ whb s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lhb(whb whbVar, Context context, f6c f6cVar, boolean z, int i) {
        super(context, f6cVar);
        this.s0 = whbVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override // thb
    public final void e(int i) {
        long j = i;
        whb whbVar = this.s0;
        whbVar.D0(j);
        f71 f71Var = whbVar.v1;
        if (f71Var != null) {
            f71Var.i(fhb.h1(false, on6.a0(null, null, 2131744571, on6.E(j, ',')), whbVar.L1), true, true);
        }
        if (this.q0) {
            ml6 ml6Var = whbVar.z1;
            ml6Var.g = j;
            whbVar.A1.set(ml6Var);
            int i2 = this.r0;
            f(ir5.b(i2, i, 3), ir5.b(i2, i, 4), true);
        }
    }

    @Override // thb
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(ir5.b(i2, i, 3), ir5.b(i2, i, 4), true);
        }
    }
}
