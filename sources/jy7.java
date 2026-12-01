// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jy7 extends xhb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(m28 m28Var, byte[] bArr) {
        if (m28Var.a() < bArr.length) {
            return false;
        }
        int i = m28Var.b;
        byte[] bArr2 = new byte[bArr.length];
        m28Var.k(0, bArr.length, bArr2);
        m28Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // xhb
    public final long b(m28 m28Var) {
        byte[] bArr = m28Var.a;
        return (this.i * z0f.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // xhb
    public final boolean c(m28 m28Var, long j, whb whbVar) {
        if (e(m28Var, o)) {
            byte[] copyOf = Arrays.copyOf(m28Var.a, m28Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = z0f.a(copyOf);
            if (((kq4) whbVar.b) == null) {
                jq4 jq4Var = new jq4();
                jq4Var.r = pj7.n("audio/ogg");
                jq4Var.s = pj7.n("audio/opus");
                jq4Var.M = i;
                jq4Var.O = 48000;
                jq4Var.v = a;
                whbVar.b = new kq4(jq4Var);
                return true;
            }
        } else {
            boolean e = e(m28Var, p);
            kq4 kq4Var = (kq4) whbVar.b;
            if (!e) {
                kq4Var.getClass();
                return false;
            }
            kq4Var.getClass();
            if (!this.n) {
                this.n = true;
                m28Var.O(8);
                gj7 a2 = ttc.a(pr5.r((String[]) o8f.b(m28Var, false, false).b));
                if (a2 != null) {
                    jq4 a3 = ((kq4) whbVar.b).a();
                    a3.l = a2.b(((kq4) whbVar.b).m);
                    whbVar.b = new kq4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // xhb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
