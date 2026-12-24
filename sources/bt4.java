// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bt4 extends uwb {
    public dt4 n;
    public q11 o;

    @Override // uwb
    public final boolean c(ye8 ye8Var, long j, s8b s8bVar) {
        byte[] bArr = ye8Var.a;
        dt4 dt4Var = this.n;
        if (dt4Var == null) {
            dt4 dt4Var2 = new dt4(17, bArr);
            this.n = dt4Var2;
            hx4 a = dt4Var2.c(Arrays.copyOfRange(bArr, 9, ye8Var.c), null).a();
            a.r = zt7.n("audio/ogg");
            s8bVar.b = new ix4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            q11 q11Var = this.o;
            if (q11Var != null) {
                q11Var.a = j;
                s8bVar.c = q11Var;
            }
            ((ix4) s8bVar.b).getClass();
            return false;
        }
        ct4 b2 = cbf.b(ye8Var);
        dt4 dt4Var3 = new dt4(dt4Var.a, dt4Var.b, dt4Var.c, dt4Var.d, dt4Var.e, dt4Var.g, dt4Var.h, dt4Var.j, b2, dt4Var.l);
        this.n = dt4Var3;
        q11 q11Var2 = new q11();
        q11Var2.c = dt4Var3;
        q11Var2.d = b2;
        q11Var2.a = -1L;
        q11Var2.b = -1L;
        this.o = q11Var2;
        return true;
    }

    @Override // uwb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
