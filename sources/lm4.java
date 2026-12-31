// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lm4 extends lfb {
    public mm4 n;
    public yz0 o;

    @Override // lfb
    public final boolean c(h48 h48Var, long j, xc9 xc9Var) {
        byte[] bArr = h48Var.a;
        mm4 mm4Var = this.n;
        if (mm4Var == null) {
            mm4 mm4Var2 = new mm4(17, bArr);
            this.n = mm4Var2;
            pq4 a = mm4Var2.c(Arrays.copyOfRange(bArr, 9, h48Var.c), null).a();
            a.r = rj7.n("audio/ogg");
            xc9Var.b = new qq4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            yz0 yz0Var = this.o;
            if (yz0Var != null) {
                yz0Var.a = j;
                xc9Var.c = yz0Var;
            }
            ((qq4) xc9Var.b).getClass();
            return false;
        }
        nw3 b2 = fxh.b(h48Var);
        mm4 mm4Var3 = new mm4(mm4Var.a, mm4Var.b, mm4Var.c, mm4Var.d, mm4Var.e, mm4Var.g, mm4Var.h, mm4Var.j, b2, mm4Var.l);
        this.n = mm4Var3;
        yz0 yz0Var2 = new yz0();
        yz0Var2.c = mm4Var3;
        yz0Var2.d = b2;
        yz0Var2.a = -1L;
        yz0Var2.b = -1L;
        this.o = yz0Var2;
        return true;
    }

    @Override // lfb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
