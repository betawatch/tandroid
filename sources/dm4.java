// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dm4 extends yhb {
    public em4 n;
    public fz0 o;

    @Override // yhb
    public final boolean c(n28 n28Var, long j, xhb xhbVar) {
        byte[] bArr = n28Var.a;
        em4 em4Var = this.n;
        if (em4Var == null) {
            em4 em4Var2 = new em4(17, bArr);
            this.n = em4Var2;
            iq4 a = em4Var2.c(Arrays.copyOfRange(bArr, 9, n28Var.c), null).a();
            a.r = pj7.n("audio/ogg");
            xhbVar.b = new jq4(a);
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
                xhbVar.c = fz0Var;
            }
            ((jq4) xhbVar.b).getClass();
            return false;
        }
        t07 b2 = pre.b(n28Var);
        em4 em4Var3 = new em4(em4Var.a, em4Var.b, em4Var.c, em4Var.d, em4Var.e, em4Var.g, em4Var.h, em4Var.j, b2, em4Var.l);
        this.n = em4Var3;
        fz0 fz0Var2 = new fz0();
        fz0Var2.c = em4Var3;
        fz0Var2.d = b2;
        fz0Var2.a = -1L;
        fz0Var2.b = -1L;
        this.o = fz0Var2;
        return true;
    }

    @Override // yhb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
