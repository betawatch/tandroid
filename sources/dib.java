// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dib extends lib {
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ int r0;
    public final /* synthetic */ oib s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dib(oib oibVar, Context context, bqd bqdVar, boolean z, int i) {
        super(context, bqdVar);
        this.s0 = oibVar;
        this.q0 = z;
        this.r0 = i;
    }

    @Override // lib
    public final void e(int i) {
        long j = i;
        oib oibVar = this.s0;
        oibVar.E0(j);
        y71 y71Var = oibVar.v1;
        if (y71Var != null) {
            y71Var.i(xhb.h1(false, oo6.a0(null, null, 2131744500, oo6.E(j, ',')), oibVar.L1), true, true);
        }
        if (this.q0) {
            mm6 mm6Var = oibVar.z1;
            mm6Var.g = j;
            oibVar.A1.set(mm6Var);
            int i2 = this.r0;
            f(es5.b(i2, i, 3), es5.b(i2, i, 4), true);
        }
    }

    @Override // lib
    public final void setValue(int i) {
        super.setValue(i);
        if (this.q0) {
            int i2 = this.r0;
            f(es5.b(i2, i, 3), es5.b(i2, i, 4), true);
        }
    }
}
