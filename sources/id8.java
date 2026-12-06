// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class id8 extends g7d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public rd d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean j0;
        boolean z;
        int i;
        int i2;
        rd rdVar = new rd(bArr.length + 1, (byte) 3);
        rdVar.o0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            j0 = rdVar.j0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (j0) {
                int i4 = i3 / 8;
                ((ByteBuffer) rdVar.c).put(i4, (byte) (rdVar.g0(i4) & (~(1 << (i3 % 8)))));
            }
            int p0 = rdVar.p0(iArr, 2);
            if (p0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (rdVar.g0(i5) & 255) + ((rdVar.g0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g0) << 3;
                if (g0 == 0) {
                    z = true;
                    i = rdVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        j0 = true;
                    }
                    if (j0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (p0 == 1) {
                fn4 fn4Var = fn4.e;
                an4 an4Var = an4.e;
                while (true) {
                    int p = fn4Var.p(rdVar, iArr);
                    if (p == 256) {
                        break;
                    }
                    if (p < 0 || p > 255) {
                        ag3.e(rdVar, iArr, p);
                        ag3.c(rdVar, iArr, an4Var);
                    }
                }
            } else {
                if (p0 != 2) {
                    throw new y40(String.format("[%s] Bad compression type '11' at the bit index '%d'.", id8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                ar[] arVarArr = new ar[2];
                ag3.d(rdVar, iArr, arVarArr);
                ar arVar = arVarArr[0];
                ar arVar2 = arVarArr[1];
                while (true) {
                    int p2 = arVar.p(rdVar, iArr);
                    if (p2 == 256) {
                        break;
                    }
                    if (p2 < 0 || p2 > 255) {
                        ag3.e(rdVar, iArr, p2);
                        ag3.c(rdVar, iArr, arVar2);
                    }
                }
            }
            z = false;
            i = rdVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (j0) {
                zArr[0] = true;
            }
        } while (!j0);
        if (zArr[0]) {
            return rdVar.s0(0, er8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            rdVar.n0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return rdVar.s0(0, ((i7 + 2) / 8) + 1);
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
            throw new f7d(42, f10.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        rd rdVar = new rd(bArr.length + 4, (byte) 3);
        rdVar.o0(bArr);
        rdVar.o0(e);
        rd rdVar2 = this.d;
        if (rdVar2 == null) {
            rdVar2 = new rd(0, (byte) 3);
            this.d = rdVar2;
        }
        int i = rdVar2.b;
        try {
            zf3.a(rdVar, rdVar2);
            rd rdVar3 = this.d;
            byte[] s0 = rdVar3.s0(i, rdVar3.b);
            rd rdVar4 = this.d;
            if (((ByteBuffer) rdVar4.c).capacity() > 0) {
                int i2 = rdVar4.b;
                byte[] s02 = rdVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                rdVar4.c = wrap;
                wrap.position(s02.length);
                rdVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new f7d(43, f10.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
