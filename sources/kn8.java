// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kn8 extends b6f {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public re d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean o0;
        boolean z;
        int i;
        int i2;
        re reVar = new re(bArr.length + 1, (byte) 3);
        reVar.u0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            o0 = reVar.o0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (o0) {
                int i4 = i3 / 8;
                ((ByteBuffer) reVar.c).put(i4, (byte) (reVar.l0(i4) & (~(1 << (i3 % 8)))));
            }
            int v0 = reVar.v0(iArr, 2);
            if (v0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int l0 = (reVar.l0(i5) & 255) + ((reVar.l0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + l0) << 3;
                if (l0 == 0) {
                    z = true;
                    i = reVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        o0 = true;
                    }
                    if (o0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (v0 == 1) {
                ps4 ps4Var = ps4.e;
                ks4 ks4Var = ks4.e;
                while (true) {
                    int q = ps4Var.q(reVar, iArr);
                    if (q == 256) {
                        break;
                    }
                    if (q < 0 || q > 255) {
                        ak3.e(reVar, iArr, q);
                        ak3.c(reVar, iArr, ks4Var);
                    }
                }
            } else {
                if (v0 != 2) {
                    throw new n60(String.format("[%s] Bad compression type '11' at the bit index '%d'.", kn8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                hs[] hsVarArr = new hs[2];
                ak3.d(reVar, iArr, hsVarArr);
                hs hsVar = hsVarArr[0];
                hs hsVar2 = hsVarArr[1];
                while (true) {
                    int q2 = hsVar.q(reVar, iArr);
                    if (q2 == 256) {
                        break;
                    }
                    if (q2 < 0 || q2 > 255) {
                        ak3.e(reVar, iArr, q2);
                        ak3.c(reVar, iArr, hsVar2);
                    }
                }
            }
            z = false;
            i = reVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (o0) {
                zArr[0] = true;
            }
        } while (!o0);
        if (zArr[0]) {
            return reVar.y0(0, g19.h(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            reVar.t0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return reVar.y0(0, ((i7 + 2) / 8) + 1);
    }

    public final byte[] b(byte[] bArr) {
        int i = this.c;
        if (i != 32768 && bArr.length >= i) {
            return bArr;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Deflater deflater = new Deflater(-1, true);
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr, 0, bArr.length);
            deflaterOutputStream.close();
            deflater.end();
            return a(byteArrayOutputStream.toByteArray());
        } catch (Exception e2) {
            throw new a6f(42, w50.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        re reVar = new re(bArr.length + 4, (byte) 3);
        reVar.u0(bArr);
        reVar.u0(e);
        re reVar2 = this.d;
        if (reVar2 == null) {
            reVar2 = new re(0, (byte) 3);
            this.d = reVar2;
        }
        int i = reVar2.b;
        try {
            zj3.a(reVar, reVar2);
            re reVar3 = this.d;
            byte[] y0 = reVar3.y0(i, reVar3.b);
            re reVar4 = this.d;
            if (((ByteBuffer) reVar4.c).capacity() > 0) {
                int i2 = reVar4.b;
                byte[] y02 = reVar4.y0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(y02);
                reVar4.c = wrap;
                wrap.position(y02.length);
                reVar4.b = y02.length;
            }
            return y0;
        } catch (Exception e2) {
            throw new a6f(43, w50.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
