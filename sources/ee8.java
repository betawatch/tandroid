// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ee8 extends r7d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public pd d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean j0;
        boolean z;
        int i;
        int i2;
        pd pdVar = new pd(bArr.length + 1, (byte) 3);
        pdVar.o0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            j0 = pdVar.j0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (j0) {
                int i4 = i3 / 8;
                ((ByteBuffer) pdVar.c).put(i4, (byte) (pdVar.g0(i4) & (~(1 << (i3 % 8)))));
            }
            int p0 = pdVar.p0(iArr, 2);
            if (p0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (pdVar.g0(i5) & 255) + ((pdVar.g0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g0) << 3;
                if (g0 == 0) {
                    z = true;
                    i = pdVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        j0 = true;
                    }
                    if (j0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (p0 == 1) {
                in4 in4Var = in4.e;
                dn4 dn4Var = dn4.e;
                while (true) {
                    int p = in4Var.p(pdVar, iArr);
                    if (p == 256) {
                        break;
                    }
                    if (p < 0 || p > 255) {
                        dg3.e(pdVar, iArr, p);
                        dg3.c(pdVar, iArr, dn4Var);
                    }
                }
            } else {
                if (p0 != 2) {
                    throw new d50(String.format("[%s] Bad compression type '11' at the bit index '%d'.", ee8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                hr[] hrVarArr = new hr[2];
                dg3.d(pdVar, iArr, hrVarArr);
                hr hrVar = hrVarArr[0];
                hr hrVar2 = hrVarArr[1];
                while (true) {
                    int p2 = hrVar.p(pdVar, iArr);
                    if (p2 == 256) {
                        break;
                    }
                    if (p2 < 0 || p2 > 255) {
                        dg3.e(pdVar, iArr, p2);
                        dg3.c(pdVar, iArr, hrVar2);
                    }
                }
            }
            z = false;
            i = pdVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (j0) {
                zArr[0] = true;
            }
        } while (!j0);
        if (zArr[0]) {
            return pdVar.s0(0, zr8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            pdVar.n0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return pdVar.s0(0, ((i7 + 2) / 8) + 1);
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
            throw new q7d(42, j10.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        pd pdVar = new pd(bArr.length + 4, (byte) 3);
        pdVar.o0(bArr);
        pdVar.o0(e);
        pd pdVar2 = this.d;
        if (pdVar2 == null) {
            pdVar2 = new pd(0, (byte) 3);
            this.d = pdVar2;
        }
        int i = pdVar2.b;
        try {
            cg3.a(pdVar, pdVar2);
            pd pdVar3 = this.d;
            byte[] s0 = pdVar3.s0(i, pdVar3.b);
            pd pdVar4 = this.d;
            if (((ByteBuffer) pdVar4.c).capacity() > 0) {
                int i2 = pdVar4.b;
                byte[] s02 = pdVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                pdVar4.c = wrap;
                wrap.position(s02.length);
                pdVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new q7d(43, j10.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
