// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q98 extends pvb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(td8 td8Var, byte[] bArr) {
        if (td8Var.a() < bArr.length) {
            return false;
        }
        int i = td8Var.b;
        byte[] bArr2 = new byte[bArr.length];
        td8Var.k(0, bArr.length, bArr2);
        td8Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // pvb
    public final long b(td8 td8Var) {
        byte[] bArr = td8Var.a;
        return (this.i * t1h.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // pvb
    public final boolean c(td8 td8Var, long j, m7b m7bVar) {
        if (e(td8Var, o)) {
            byte[] copyOf = Arrays.copyOf(td8Var.a, td8Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = t1h.a(copyOf);
            if (((bx4) m7bVar.b) == null) {
                ax4 ax4Var = new ax4();
                ax4Var.r = ht7.n("audio/ogg");
                ax4Var.s = ht7.n("audio/opus");
                ax4Var.M = i;
                ax4Var.O = 48000;
                ax4Var.v = a;
                m7bVar.b = new bx4(ax4Var);
                return true;
            }
        } else {
            boolean e = e(td8Var, p);
            bx4 bx4Var = (bx4) m7bVar.b;
            if (!e) {
                bx4Var.getClass();
                return false;
            }
            bx4Var.getClass();
            if (!this.n) {
                this.n = true;
                td8Var.O(8);
                ys7 a2 = rte.a(r06.r((String[]) r9h.b(td8Var, false, false).b));
                if (a2 != null) {
                    ax4 a3 = ((bx4) m7bVar.b).a();
                    a3.l = a2.b(((bx4) m7bVar.b).m);
                    m7bVar.b = new bx4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // pvb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
