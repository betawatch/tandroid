// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class t28 extends bnb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(v68 v68Var, byte[] bArr) {
        if (v68Var.a() < bArr.length) {
            return false;
        }
        int i = v68Var.b;
        byte[] bArr2 = new byte[bArr.length];
        v68Var.k(0, bArr.length, bArr2);
        v68Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // bnb
    public final long b(v68 v68Var) {
        byte[] bArr = v68Var.a;
        return (this.i * r6f.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // bnb
    public final boolean c(v68 v68Var, long j, rq4 rq4Var) {
        if (e(v68Var, o)) {
            byte[] copyOf = Arrays.copyOf(v68Var.a, v68Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = r6f.a(copyOf);
            if (((is4) rq4Var.b) == null) {
                hs4 hs4Var = new hs4();
                hs4Var.r = wm7.n("audio/ogg");
                hs4Var.s = wm7.n("audio/opus");
                hs4Var.M = i;
                hs4Var.O = 48000;
                hs4Var.v = a;
                rq4Var.b = new is4(hs4Var);
                return true;
            }
        } else {
            boolean e = e(v68Var, p);
            is4 is4Var = (is4) rq4Var.b;
            if (!e) {
                is4Var.getClass();
                return false;
            }
            is4Var.getClass();
            if (!this.n) {
                this.n = true;
                v68Var.O(8);
                nm7 a2 = dzc.a(bv5.r((String[]) hef.b(v68Var, false, false).b));
                if (a2 != null) {
                    hs4 a3 = ((is4) rq4Var.b).a();
                    a3.l = a2.b(((is4) rq4Var.b).m);
                    rq4Var.b = new is4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // bnb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
