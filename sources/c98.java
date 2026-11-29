// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c98 extends a2d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public ee d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean i0;
        boolean z;
        int i;
        int i2;
        ee eeVar = new ee(bArr.length + 1, (byte) 3);
        eeVar.n0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            i0 = eeVar.i0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (i0) {
                int i4 = i3 / 8;
                ((ByteBuffer) eeVar.c).put(i4, (byte) (eeVar.g0(i4) & (~(1 << (i3 % 8)))));
            }
            int o0 = eeVar.o0(iArr, 2);
            if (o0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (eeVar.g0(i5) & 255) + ((eeVar.g0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g0) << 3;
                if (g0 == 0) {
                    z = true;
                    i = eeVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        i0 = true;
                    }
                    if (i0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (o0 == 1) {
                fl4 fl4Var = fl4.e;
                al4 al4Var = al4.e;
                while (true) {
                    int m = fl4Var.m(eeVar, iArr);
                    if (m == 256) {
                        break;
                    }
                    if (m < 0 || m > 255) {
                        ef3.e(eeVar, iArr, m);
                        ef3.c(eeVar, iArr, al4Var);
                    }
                }
            } else {
                if (o0 != 2) {
                    throw new v40(String.format("[%s] Bad compression type '11' at the bit index '%d'.", c98.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                ir[] irVarArr = new ir[2];
                ef3.d(eeVar, iArr, irVarArr);
                ir irVar = irVarArr[0];
                ir irVar2 = irVarArr[1];
                while (true) {
                    int m2 = irVar.m(eeVar, iArr);
                    if (m2 == 256) {
                        break;
                    }
                    if (m2 < 0 || m2 > 255) {
                        ef3.e(eeVar, iArr, m2);
                        ef3.c(eeVar, iArr, irVar2);
                    }
                }
            }
            z = false;
            i = eeVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (i0) {
                zArr[0] = true;
            }
        } while (!i0);
        if (zArr[0]) {
            return eeVar.s0(0, um8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            eeVar.m0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return eeVar.s0(0, ((i7 + 2) / 8) + 1);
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
            throw new z1d(42, b10.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        ee eeVar = new ee(bArr.length + 4, (byte) 3);
        eeVar.n0(bArr);
        eeVar.n0(e);
        ee eeVar2 = this.d;
        if (eeVar2 == null) {
            eeVar2 = new ee(0, (byte) 3);
            this.d = eeVar2;
        }
        int i = eeVar2.b;
        try {
            df3.a(eeVar, eeVar2);
            ee eeVar3 = this.d;
            byte[] s0 = eeVar3.s0(i, eeVar3.b);
            ee eeVar4 = this.d;
            if (((ByteBuffer) eeVar4.c).capacity() > 0) {
                int i2 = eeVar4.b;
                byte[] s02 = eeVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                eeVar4.c = wrap;
                wrap.position(s02.length);
                eeVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new z1d(43, b10.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
