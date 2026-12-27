// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ss4 extends pvb {
    public us4 n;
    public k11 o;

    @Override // pvb
    public final boolean c(td8 td8Var, long j, m7b m7bVar) {
        byte[] bArr = td8Var.a;
        us4 us4Var = this.n;
        if (us4Var == null) {
            us4 us4Var2 = new us4(17, bArr);
            this.n = us4Var2;
            ax4 a = us4Var2.c(Arrays.copyOfRange(bArr, 9, td8Var.c), null).a();
            a.r = ht7.n("audio/ogg");
            m7bVar.b = new bx4(a);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            k11 k11Var = this.o;
            if (k11Var != null) {
                k11Var.a = j;
                m7bVar.c = k11Var;
            }
            ((bx4) m7bVar.b).getClass();
            return false;
        }
        ts4 b2 = ysg.b(td8Var);
        us4 us4Var3 = new us4(us4Var.a, us4Var.b, us4Var.c, us4Var.d, us4Var.e, us4Var.g, us4Var.h, us4Var.j, b2, us4Var.l);
        this.n = us4Var3;
        k11 k11Var2 = new k11();
        k11Var2.c = us4Var3;
        k11Var2.d = b2;
        k11Var2.a = -1L;
        k11Var2.b = -1L;
        this.o = k11Var2;
        return true;
    }

    @Override // pvb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
