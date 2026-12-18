// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ms1 extends an0 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ zw1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms1(zw1 zw1Var, f6c f6cVar, int i, byte b) {
        super(i, f6cVar);
        this.s = b;
        this.w = zw1Var;
    }

    @Override // an0, zm0
    public final int G0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.G0();
        }
    }

    @Override // an0, zm0
    public final int O() {
        xw1 xw1Var;
        switch (this.s) {
            case 0:
                int O = super.O();
                if (O == 0 || (xw1Var = this.w.Ka) == null || !xw1Var.a()) {
                    return O;
                }
                return 385875967;
            case 1:
                return 0;
            default:
                return super.O();
        }
    }

    @Override // an0, zm0
    public final int j() {
        int i;
        int i2;
        byte b = this.s;
        zw1 zw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) zw1Var).currentAccount;
                if (!pfe.d(i, zw1Var.Ka)) {
                    return lq2.o(zw1Var.getThemedColor(j6c.De), v18.d4);
                }
                xw1 xw1Var = zw1Var.Ka;
                if (xw1Var == null || xw1Var.a()) {
                    a();
                    return this.d;
                }
                a();
                return lq2.o(this.d, v18.s3);
            case 1:
                return zw1Var.x.j();
            default:
                i2 = ((e) zw1Var).currentAccount;
                if (!pfe.d(i2, zw1Var.Ka)) {
                    return lq2.o(zw1Var.getThemedColor(j6c.X5), v18.d4);
                }
                xw1 xw1Var2 = zw1Var.Ka;
                if (xw1Var2 == null || xw1Var2.a()) {
                    a();
                    return this.d;
                }
                a();
                return lq2.o(this.d, v18.s3);
        }
    }
}
