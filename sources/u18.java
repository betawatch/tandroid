// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class u18 extends ilb {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(z58 z58Var, byte[] bArr) {
        if (z58Var.a() < bArr.length) {
            return false;
        }
        int i = z58Var.b;
        byte[] bArr2 = new byte[bArr.length];
        z58Var.k(0, bArr.length, bArr2);
        z58Var.N(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // ilb
    public final long b(z58 z58Var) {
        byte[] bArr = z58Var.a;
        return (this.i * s4f.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // ilb
    public final boolean c(z58 z58Var, long j, dq4 dq4Var) {
        if (e(z58Var, o)) {
            byte[] copyOf = Arrays.copyOf(z58Var.a, z58Var.c);
            int i = copyOf[9] & 255;
            ArrayList a = s4f.a(copyOf);
            if (((ur4) dq4Var.b) == null) {
                tr4 tr4Var = new tr4();
                tr4Var.r = gm7.n("audio/ogg");
                tr4Var.s = gm7.n("audio/opus");
                tr4Var.M = i;
                tr4Var.O = 48000;
                tr4Var.v = a;
                dq4Var.b = new ur4(tr4Var);
                return true;
            }
        } else {
            boolean e = e(z58Var, p);
            ur4 ur4Var = (ur4) dq4Var.b;
            if (!e) {
                ur4Var.getClass();
                return false;
            }
            ur4Var.getClass();
            if (!this.n) {
                this.n = true;
                z58Var.O(8);
                xl7 a2 = gxc.a(cu5.r((String[]) hcf.b(z58Var, false, false).b));
                if (a2 != null) {
                    tr4 a3 = ((ur4) dq4Var.b).a();
                    a3.l = a2.b(((ur4) dq4Var.b).m);
                    dq4Var.b = new ur4(a3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // ilb
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
