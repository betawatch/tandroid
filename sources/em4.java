// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class em4 extends xhb {
    public fm4 n;
    public fz0 o;

    @Override // xhb
    public final boolean c(m28 m28Var, long j, whb whbVar) {
        byte[] bArr = m28Var.a;
        fm4 fm4Var = this.n;
        if (fm4Var == null) {
            fm4 fm4Var2 = new fm4(17, bArr);
            this.n = fm4Var2;
            jq4 a = fm4Var2.c(Arrays.copyOfRange(bArr, 9, m28Var.c), null).a();
            a.r = pj7.n("audio/ogg");
            whbVar.b = new kq4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            fz0 fz0Var = this.o;
            if (fz0Var != null) {
                fz0Var.a = j;
                whbVar.c = fz0Var;
            }
            ((kq4) whbVar.b).getClass();
            return false;
        }
        u07 b2 = ore.b(m28Var);
        fm4 fm4Var3 = new fm4(fm4Var.a, fm4Var.b, fm4Var.c, fm4Var.d, fm4Var.e, fm4Var.g, fm4Var.h, fm4Var.j, b2, fm4Var.l);
        this.n = fm4Var3;
        fz0 fz0Var2 = new fz0();
        fz0Var2.c = fm4Var3;
        fz0Var2.d = b2;
        fz0Var2.a = -1L;
        fz0Var2.b = -1L;
        this.o = fz0Var2;
        return true;
    }

    @Override // xhb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
