// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kf8 extends x9d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public qd d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean i0;
        boolean z;
        int i;
        int i2;
        qd qdVar = new qd(bArr.length + 1, (byte) 3);
        qdVar.n0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            i0 = qdVar.i0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (i0) {
                int i4 = i3 / 8;
                ((ByteBuffer) qdVar.c).put(i4, (byte) (qdVar.e0(i4) & (~(1 << (i3 % 8)))));
            }
            int o0 = qdVar.o0(iArr, 2);
            if (o0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int e0 = (qdVar.e0(i5) & 255) + ((qdVar.e0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + e0) << 3;
                if (e0 == 0) {
                    z = true;
                    i = qdVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        i0 = true;
                    }
                    if (i0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (o0 == 1) {
                zn4 zn4Var = zn4.e;
                un4 un4Var = un4.e;
                while (true) {
                    int p = zn4Var.p(qdVar, iArr);
                    if (p == 256) {
                        break;
                    }
                    if (p < 0 || p > 255) {
                        qg3.e(qdVar, iArr, p);
                        qg3.c(qdVar, iArr, un4Var);
                    }
                }
            } else {
                if (o0 != 2) {
                    throw new e50(String.format("[%s] Bad compression type '11' at the bit index '%d'.", kf8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                ir[] irVarArr = new ir[2];
                qg3.d(qdVar, iArr, irVarArr);
                ir irVar = irVarArr[0];
                ir irVar2 = irVarArr[1];
                while (true) {
                    int p2 = irVar.p(qdVar, iArr);
                    if (p2 == 256) {
                        break;
                    }
                    if (p2 < 0 || p2 > 255) {
                        qg3.e(qdVar, iArr, p2);
                        qg3.c(qdVar, iArr, irVar2);
                    }
                }
            }
            z = false;
            i = qdVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (i0) {
                zArr[0] = true;
            }
        } while (!i0);
        if (zArr[0]) {
            return qdVar.r0(0, dt8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            qdVar.m0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return qdVar.r0(0, ((i7 + 2) / 8) + 1);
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
            throw new w9d(42, o40.j("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        qd qdVar = new qd(bArr.length + 4, (byte) 3);
        qdVar.n0(bArr);
        qdVar.n0(e);
        qd qdVar2 = this.d;
        if (qdVar2 == null) {
            qdVar2 = new qd(0, (byte) 3);
            this.d = qdVar2;
        }
        int i = qdVar2.b;
        try {
            pg3.a(qdVar, qdVar2);
            qd qdVar3 = this.d;
            byte[] r0 = qdVar3.r0(i, qdVar3.b);
            qd qdVar4 = this.d;
            if (((ByteBuffer) qdVar4.c).capacity() > 0) {
                int i2 = qdVar4.b;
                byte[] r02 = qdVar4.r0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(r02);
                qdVar4.c = wrap;
                wrap.position(r02.length);
                qdVar4.b = r02.length;
            }
            return r0;
        } catch (Exception e2) {
            throw new w9d(43, o40.j("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
