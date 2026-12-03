// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class az7 extends rib {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(d38 d38Var, byte[] bArr) {
        if (d38Var.a() < bArr.length) {
            return false;
        }
        int i = d38Var.b;
        byte[] bArr2 = new byte[bArr.length];
        d38Var.k(0, bArr.length, bArr2);
        d38Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // rib
    public final long b(d38 d38Var) {
        byte[] bArr = d38Var.a;
        return (this.i * y1f.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // rib
    public final boolean c(d38 d38Var, long j, qib qibVar) {
        if (e(d38Var, o)) {
            byte[] copyOf = Arrays.copyOf(d38Var.a, d38Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = y1f.a(copyOf);
            if (((dr4) qibVar.b) == null) {
                cr4 cr4Var = new cr4();
                cr4Var.r = jk7.n("audio/ogg");
                cr4Var.s = jk7.n("audio/opus");
                cr4Var.M = i;
                cr4Var.O = 48000;
                cr4Var.v = a;
                qibVar.b = new dr4(cr4Var);
                return true;
            }
        } else {
            boolean e = e(d38Var, p);
            dr4 dr4Var = (dr4) qibVar.b;
            if (!e) {
                dr4Var.getClass();
                return false;
            }
            dr4Var.getClass();
            if (!this.n) {
                this.n = true;
                d38Var.O(8);
                ak7 a2 = quc.a(js5.r((String[]) p9f.b(d38Var, false, false).b));
                if (a2 != null) {
                    cr4 a3 = ((dr4) qibVar.b).a();
                    a3.l = a2.b(((dr4) qibVar.b).m);
                    qibVar.b = new dr4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // rib
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
