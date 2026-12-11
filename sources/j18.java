// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class j18 extends dlb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(o58 o58Var, byte[] bArr) {
        if (o58Var.a() < bArr.length) {
            return false;
        }
        int i = o58Var.b;
        byte[] bArr2 = new byte[bArr.length];
        o58Var.k(0, bArr.length, bArr2);
        o58Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // dlb
    public final long b(o58 o58Var) {
        byte[] bArr = o58Var.a;
        return (this.i * j4f.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // dlb
    public final boolean c(o58 o58Var, long j, bq4 bq4Var) {
        if (e(o58Var, o)) {
            byte[] copyOf = Arrays.copyOf(o58Var.a, o58Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = j4f.a(copyOf);
            if (((sr4) bq4Var.b) == null) {
                rr4 rr4Var = new rr4();
                rr4Var.r = tl7.n("audio/ogg");
                rr4Var.s = tl7.n("audio/opus");
                rr4Var.M = i;
                rr4Var.O = 48000;
                rr4Var.v = a;
                bq4Var.b = new sr4(rr4Var);
                return true;
            }
        } else {
            boolean e = e(o58Var, p);
            sr4 sr4Var = (sr4) bq4Var.b;
            if (!e) {
                sr4Var.getClass();
                return false;
            }
            sr4Var.getClass();
            if (!this.n) {
                this.n = true;
                o58Var.O(8);
                kl7 a2 = xwc.a(bu5.r((String[]) zbf.b(o58Var, false, false).b));
                if (a2 != null) {
                    rr4 a3 = ((sr4) bq4Var.b).a();
                    a3.l = a2.b(((sr4) bq4Var.b).m);
                    bq4Var.b = new sr4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // dlb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
