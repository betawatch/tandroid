// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nn4 extends ilb {
    public on4 n;
    public c01 o;

    @Override // ilb
    public final boolean c(z58 z58Var, long j, dq4 dq4Var) {
        byte[] bArr = z58Var.a;
        on4 on4Var = this.n;
        if (on4Var == null) {
            on4 on4Var2 = new on4(17, bArr);
            this.n = on4Var2;
            tr4 a = on4Var2.c(Arrays.copyOfRange(bArr, 9, z58Var.c), null).a();
            a.r = gm7.n("audio/ogg");
            dq4Var.b = new ur4(a);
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
                dq4Var.c = c01Var;
            }
            ((ur4) dq4Var.b).getClass();
            return false;
        }
        i37 b2 = bve.b(z58Var);
        on4 on4Var3 = new on4(on4Var.a, on4Var.b, on4Var.c, on4Var.d, on4Var.e, on4Var.g, on4Var.h, on4Var.j, b2, on4Var.l);
        this.n = on4Var3;
        c01 c01Var2 = new c01();
        c01Var2.c = on4Var3;
        c01Var2.d = b2;
        c01Var2.a = -1L;
        c01Var2.b = -1L;
        this.o = c01Var2;
        return true;
    }

    @Override // ilb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
