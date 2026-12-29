// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o48 extends umb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(r88 r88Var, byte[] bArr) {
        if (r88Var.a() < bArr.length) {
            return false;
        }
        int i = r88Var.b;
        byte[] bArr2 = new byte[bArr.length];
        r88Var.k(0, bArr.length, bArr2);
        r88Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // umb
    public final long b(r88 r88Var) {
        byte[] bArr = r88Var.a;
        return (this.i * pxh.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // umb
    public final boolean c(r88 r88Var, long j, ul9 ul9Var) {
        if (e(r88Var, o)) {
            byte[] copyOf = Arrays.copyOf(r88Var.a, r88Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = pxh.a(copyOf);
            if (((et4) ul9Var.b) == null) {
                dt4 dt4Var = new dt4();
                dt4Var.r = xn7.n("audio/ogg");
                dt4Var.s = xn7.n("audio/opus");
                dt4Var.M = i;
                dt4Var.O = 48000;
                dt4Var.v = a;
                ul9Var.b = new et4(dt4Var);
                return true;
            }
        } else {
            boolean e = e(r88Var, p);
            et4 et4Var = (et4) ul9Var.b;
            if (!e) {
                et4Var.getClass();
                return false;
            }
            et4Var.getClass();
            if (!this.n) {
                this.n = true;
                r88Var.O(8);
                on7 a2 = mpf.a(fv5.r(b6i.b(r88Var, false, false).a));
                if (a2 != null) {
                    dt4 a3 = ((et4) ul9Var.b).a();
                    a3.l = a2.b(((et4) ul9Var.b).m);
                    ul9Var.b = new et4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // umb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
