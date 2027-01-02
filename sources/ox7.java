// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ox7 extends cab {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(r18 r18Var, byte[] bArr) {
        if (r18Var.a() < bArr.length) {
            return false;
        }
        int i = r18Var.b;
        byte[] bArr2 = new byte[bArr.length];
        r18Var.k(0, bArr.length, bArr2);
        r18Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // cab
    public final long b(r18 r18Var) {
        byte[] bArr = r18Var.a;
        return (this.i * h6i.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // cab
    public final boolean c(r18 r18Var, long j, lq8 lq8Var) {
        if (e(r18Var, o)) {
            byte[] copyOf = Arrays.copyOf(r18Var.a, r18Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = h6i.a(copyOf);
            if (((wo4) lq8Var.b) == null) {
                vo4 vo4Var = new vo4();
                vo4Var.r = ch7.n("audio/ogg");
                vo4Var.s = ch7.n("audio/opus");
                vo4Var.M = i;
                vo4Var.O = 48000;
                vo4Var.v = a;
                lq8Var.b = new wo4(vo4Var);
                return true;
            }
        } else {
            boolean e = e(r18Var, p);
            wo4 wo4Var = (wo4) lq8Var.b;
            if (!e) {
                wo4Var.getClass();
                return false;
            }
            wo4Var.getClass();
            if (!this.n) {
                this.n = true;
                r18Var.O(8);
                tg7 a2 = nxf.a(xp5.r(ifi.b(r18Var, false, false).a));
                if (a2 != null) {
                    vo4 a3 = ((wo4) lq8Var.b).a();
                    a3.l = a2.b(((wo4) lq8Var.b).m);
                    lq8Var.b = new wo4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // cab
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
