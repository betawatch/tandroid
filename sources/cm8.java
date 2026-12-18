// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cm8 extends gkd {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public rd d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean o0;
        boolean z;
        int i;
        int i2;
        rd rdVar = new rd(bArr.length + 1, (byte) 3);
        rdVar.t0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            o0 = rdVar.o0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (o0) {
                int i4 = i3 / 8;
                ((ByteBuffer) rdVar.c).put(i4, (byte) (rdVar.l0(i4) & (~(1 << (i3 % 8)))));
            }
            int u0 = rdVar.u0(iArr, 2);
            if (u0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int l0 = (rdVar.l0(i5) & 255) + ((rdVar.l0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + l0) << 3;
                if (l0 == 0) {
                    z = true;
                    i = rdVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        o0 = true;
                    }
                    if (o0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (u0 == 1) {
                rr4 rr4Var = rr4.e;
                mr4 mr4Var = mr4.e;
                while (true) {
                    int q = rr4Var.q(rdVar, iArr);
                    if (q == 256) {
                        break;
                    }
                    if (q < 0 || q > 255) {
                        ej3.e(rdVar, iArr, q);
                        ej3.c(rdVar, iArr, mr4Var);
                    }
                }
            } else {
                if (u0 != 2) {
                    throw new p50(String.format("[%s] Bad compression type '11' at the bit index '%d'.", cm8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                jr[] jrVarArr = new jr[2];
                ej3.d(rdVar, iArr, jrVarArr);
                jr jrVar = jrVarArr[0];
                jr jrVar2 = jrVarArr[1];
                while (true) {
                    int q2 = jrVar.q(rdVar, iArr);
                    if (q2 == 256) {
                        break;
                    }
                    if (q2 < 0 || q2 > 255) {
                        ej3.e(rdVar, iArr, q2);
                        ej3.c(rdVar, iArr, jrVar2);
                    }
                }
            }
            z = false;
            i = rdVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (o0) {
                zArr[0] = true;
            }
        } while (!o0);
        if (zArr[0]) {
            return rdVar.x0(0, wz8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            rdVar.s0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return rdVar.x0(0, ((i7 + 2) / 8) + 1);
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
            throw new fkd(42, y40.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        rd rdVar = new rd(bArr.length + 4, (byte) 3);
        rdVar.t0(bArr);
        rdVar.t0(e);
        rd rdVar2 = this.d;
        if (rdVar2 == null) {
            rdVar2 = new rd(0, (byte) 3);
            this.d = rdVar2;
        }
        int i = rdVar2.b;
        try {
            dj3.a(rdVar, rdVar2);
            rd rdVar3 = this.d;
            byte[] x0 = rdVar3.x0(i, rdVar3.b);
            rd rdVar4 = this.d;
            if (((ByteBuffer) rdVar4.c).capacity() > 0) {
                int i2 = rdVar4.b;
                byte[] x02 = rdVar4.x0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(x02);
                rdVar4.c = wrap;
                wrap.position(x02.length);
                rdVar4.b = x02.length;
            }
            return x0;
        } catch (Exception e2) {
            throw new fkd(43, y40.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
