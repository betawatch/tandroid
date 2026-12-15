// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ao4 extends pmb {
    public bo4 n;
    public c01 o;

    @Override // pmb
    public final boolean c(p68 p68Var, long j, oq4 oq4Var) {
        byte[] bArr = p68Var.a;
        bo4 bo4Var = this.n;
        if (bo4Var == null) {
            bo4 bo4Var2 = new bo4(17, bArr);
            this.n = bo4Var2;
            es4 a = bo4Var2.c(Arrays.copyOfRange(bArr, 9, p68Var.c), null).a();
            a.r = qm7.n("audio/ogg");
            oq4Var.b = new fs4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            c01 c01Var = this.o;
            if (c01Var != null) {
                c01Var.a = j;
                oq4Var.c = c01Var;
            }
            ((fs4) oq4Var.b).getClass();
            return false;
        }
        r37 b2 = qwe.b(p68Var);
        bo4 bo4Var3 = new bo4(bo4Var.a, bo4Var.b, bo4Var.c, bo4Var.d, bo4Var.e, bo4Var.g, bo4Var.h, bo4Var.j, b2, bo4Var.l);
        this.n = bo4Var3;
        c01 c01Var2 = new c01();
        c01Var2.c = bo4Var3;
        c01Var2.d = b2;
        c01Var2.a = -1L;
        c01Var2.b = -1L;
        this.o = c01Var2;
        return true;
    }

    @Override // pmb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
