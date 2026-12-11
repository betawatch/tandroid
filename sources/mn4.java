// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mn4 extends dlb {
    public nn4 n;
    public c01 o;

    @Override // dlb
    public final boolean c(o58 o58Var, long j, bq4 bq4Var) {
        byte[] bArr = o58Var.a;
        nn4 nn4Var = this.n;
        if (nn4Var == null) {
            nn4 nn4Var2 = new nn4(17, bArr);
            this.n = nn4Var2;
            rr4 a = nn4Var2.c(Arrays.copyOfRange(bArr, 9, o58Var.c), null).a();
            a.r = tl7.n("audio/ogg");
            bq4Var.b = new sr4(a);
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
                bq4Var.c = c01Var;
            }
            ((sr4) bq4Var.b).getClass();
            return false;
        }
        w27 b2 = tue.b(o58Var);
        nn4 nn4Var3 = new nn4(nn4Var.a, nn4Var.b, nn4Var.c, nn4Var.d, nn4Var.e, nn4Var.g, nn4Var.h, nn4Var.j, b2, nn4Var.l);
        this.n = nn4Var3;
        c01 c01Var2 = new c01();
        c01Var2.c = nn4Var3;
        c01Var2.d = b2;
        c01Var2.a = -1L;
        c01Var2.b = -1L;
        this.o = c01Var2;
        return true;
    }

    @Override // dlb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
