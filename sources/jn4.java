// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jn4 extends mkb {
    public kn4 n;
    public xz0 o;

    @Override // mkb
    public final boolean c(r48 r48Var, long j, xp4 xp4Var) {
        byte[] bArr = r48Var.a;
        kn4 kn4Var = this.n;
        if (kn4Var == null) {
            kn4 kn4Var2 = new kn4(17, bArr);
            this.n = kn4Var2;
            nr4 a = kn4Var2.c(Arrays.copyOfRange(bArr, 9, r48Var.c), null).a();
            a.r = al7.n("audio/ogg");
            xp4Var.b = new or4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            xz0 xz0Var = this.o;
            if (xz0Var != null) {
                xz0Var.a = j;
                xp4Var.c = xz0Var;
            }
            ((or4) xp4Var.b).getClass();
            return false;
        }
        e27 b2 = iue.b(r48Var);
        kn4 kn4Var3 = new kn4(kn4Var.a, kn4Var.b, kn4Var.c, kn4Var.d, kn4Var.e, kn4Var.g, kn4Var.h, kn4Var.j, b2, kn4Var.l);
        this.n = kn4Var3;
        xz0 xz0Var2 = new xz0();
        xz0Var2.c = kn4Var3;
        xz0Var2.d = b2;
        xz0Var2.a = -1L;
        xz0Var2.b = -1L;
        this.o = xz0Var2;
        return true;
    }

    @Override // mkb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
