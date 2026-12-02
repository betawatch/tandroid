// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class db8 extends m4d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public dd d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean i0;
        boolean z;
        int i;
        int i2;
        dd ddVar = new dd(bArr.length + 1, (byte) 3);
        ddVar.n0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            i0 = ddVar.i0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (i0) {
                int i4 = i3 / 8;
                ((ByteBuffer) ddVar.c).put(i4, (byte) (ddVar.g0(i4) & (~(1 << (i3 % 8)))));
            }
            int o0 = ddVar.o0(iArr, 2);
            if (o0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (ddVar.g0(i5) & 255) + ((ddVar.g0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g0) << 3;
                if (g0 == 0) {
                    z = true;
                    i = ddVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        i0 = true;
                    }
                    if (i0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (o0 == 1) {
                zl4 zl4Var = zl4.e;
                ul4 ul4Var = ul4.e;
                while (true) {
                    int p = zl4Var.p(ddVar, iArr);
                    if (p == 256) {
                        break;
                    }
                    if (p < 0 || p > 255) {
                        bf3.e(ddVar, iArr, p);
                        bf3.c(ddVar, iArr, ul4Var);
                    }
                }
            } else {
                if (o0 != 2) {
                    throw new f40(String.format("[%s] Bad compression type '11' at the bit index '%d'.", db8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                hq[] hqVarArr = new hq[2];
                bf3.d(ddVar, iArr, hqVarArr);
                hq hqVar = hqVarArr[0];
                hq hqVar2 = hqVarArr[1];
                while (true) {
                    int p2 = hqVar.p(ddVar, iArr);
                    if (p2 == 256) {
                        break;
                    }
                    if (p2 < 0 || p2 > 255) {
                        bf3.e(ddVar, iArr, p2);
                        bf3.c(ddVar, iArr, hqVar2);
                    }
                }
            }
            z = false;
            i = ddVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (i0) {
                zArr[0] = true;
            }
        } while (!i0);
        if (zArr[0]) {
            return ddVar.s0(0, zo8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            ddVar.m0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return ddVar.s0(0, ((i7 + 2) / 8) + 1);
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
            throw new l4d(42, m00.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        dd ddVar = new dd(bArr.length + 4, (byte) 3);
        ddVar.n0(bArr);
        ddVar.n0(e);
        dd ddVar2 = this.d;
        if (ddVar2 == null) {
            ddVar2 = new dd(0, (byte) 3);
            this.d = ddVar2;
        }
        int i = ddVar2.b;
        try {
            af3.a(ddVar, ddVar2);
            dd ddVar3 = this.d;
            byte[] s0 = ddVar3.s0(i, ddVar3.b);
            dd ddVar4 = this.d;
            if (((ByteBuffer) ddVar4.c).capacity() > 0) {
                int i2 = ddVar4.b;
                byte[] s02 = ddVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                ddVar4.c = wrap;
                wrap.position(s02.length);
                ddVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new l4d(43, m00.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
