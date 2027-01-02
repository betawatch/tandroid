// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sk4 extends cab {
    public tk4 n;
    public tz0 o;

    @Override // cab
    public final boolean c(r18 r18Var, long j, lq8 lq8Var) {
        byte[] bArr = r18Var.a;
        tk4 tk4Var = this.n;
        if (tk4Var == null) {
            tk4 tk4Var2 = new tk4(17, bArr);
            this.n = tk4Var2;
            vo4 a = tk4Var2.c(Arrays.copyOfRange(bArr, 9, r18Var.c), null).a();
            a.r = ch7.n("audio/ogg");
            lq8Var.b = new wo4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            tz0 tz0Var = this.o;
            if (tz0Var != null) {
                tz0Var.a = j;
                lq8Var.c = tz0Var;
            }
            ((wo4) lq8Var.b).getClass();
            return false;
        }
        cu3 b2 = gxh.b(r18Var);
        tk4 tk4Var3 = new tk4(tk4Var.a, tk4Var.b, tk4Var.c, tk4Var.d, tk4Var.e, tk4Var.g, tk4Var.h, tk4Var.j, b2, tk4Var.l);
        this.n = tk4Var3;
        tz0 tz0Var2 = new tz0();
        tz0Var2.c = tk4Var3;
        tz0Var2.d = b2;
        tz0Var2.a = -1L;
        tz0Var2.b = -1L;
        this.o = tz0Var2;
        return true;
    }

    @Override // cab
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
