// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class on8 extends vmd {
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
        reVar.t0(bArr);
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
            int u0 = reVar.u0(iArr, 2);
            if (u0 == 0) {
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
            } else if (u0 == 1) {
                xs4 xs4Var = xs4.e;
                ss4 ss4Var = ss4.e;
                while (true) {
                    int q = xs4Var.q(reVar, iArr);
                    if (q == 256) {
                        break;
                    }
                    if (q < 0 || q > 255) {
                        jk3.e(reVar, iArr, q);
                        jk3.c(reVar, iArr, ss4Var);
                    }
                }
            } else {
                if (u0 != 2) {
                    throw new p60(String.format("[%s] Bad compression type '11' at the bit index '%d'.", on8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                js[] jsVarArr = new js[2];
                jk3.d(reVar, iArr, jsVarArr);
                js jsVar = jsVarArr[0];
                js jsVar2 = jsVarArr[1];
                while (true) {
                    int q2 = jsVar.q(reVar, iArr);
                    if (q2 == 256) {
                        break;
                    }
                    if (q2 < 0 || q2 > 255) {
                        jk3.e(reVar, iArr, q2);
                        jk3.c(reVar, iArr, jsVar2);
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
            return reVar.y0(0, j19.h(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            reVar.s0(0);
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
            throw new umd(42, y50.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        re reVar = new re(bArr.length + 4, (byte) 3);
        reVar.t0(bArr);
        reVar.t0(e);
        re reVar2 = this.d;
        if (reVar2 == null) {
            reVar2 = new re(0, (byte) 3);
            this.d = reVar2;
        }
        int i = reVar2.b;
        try {
            ik3.a(reVar, reVar2);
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
            throw new umd(43, y50.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
