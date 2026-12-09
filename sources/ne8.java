// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ne8 extends a8d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public qd d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean j0;
        boolean z;
        int i;
        int i2;
        qd qdVar = new qd(bArr.length + 1, (byte) 3);
        qdVar.o0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            j0 = qdVar.j0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (j0) {
                int i4 = i3 / 8;
                ((ByteBuffer) qdVar.c).put(i4, (byte) (qdVar.g0(i4) & (~(1 << (i3 % 8)))));
            }
            int p0 = qdVar.p0(iArr, 2);
            if (p0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (qdVar.g0(i5) & 255) + ((qdVar.g0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g0) << 3;
                if (g0 == 0) {
                    z = true;
                    i = qdVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        j0 = true;
                    }
                    if (j0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (p0 == 1) {
                jn4 jn4Var = jn4.e;
                en4 en4Var = en4.e;
                while (true) {
                    int p = jn4Var.p(qdVar, iArr);
                    if (p == 256) {
                        break;
                    }
                    if (p < 0 || p > 255) {
                        eg3.e(qdVar, iArr, p);
                        eg3.c(qdVar, iArr, en4Var);
                    }
                }
            } else {
                if (p0 != 2) {
                    throw new d50(String.format("[%s] Bad compression type '11' at the bit index '%d'.", ne8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                hr[] hrVarArr = new hr[2];
                eg3.d(qdVar, iArr, hrVarArr);
                hr hrVar = hrVarArr[0];
                hr hrVar2 = hrVarArr[1];
                while (true) {
                    int p2 = hrVar.p(qdVar, iArr);
                    if (p2 == 256) {
                        break;
                    }
                    if (p2 < 0 || p2 > 255) {
                        eg3.e(qdVar, iArr, p2);
                        eg3.c(qdVar, iArr, hrVar2);
                    }
                }
            }
            z = false;
            i = qdVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (j0) {
                zArr[0] = true;
            }
        } while (!j0);
        if (zArr[0]) {
            return qdVar.s0(0, js8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            qdVar.n0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return qdVar.s0(0, ((i7 + 2) / 8) + 1);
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
            throw new z7d(42, k10.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        qd qdVar = new qd(bArr.length + 4, (byte) 3);
        qdVar.o0(bArr);
        qdVar.o0(e);
        qd qdVar2 = this.d;
        if (qdVar2 == null) {
            qdVar2 = new qd(0, (byte) 3);
            this.d = qdVar2;
        }
        int i = qdVar2.b;
        try {
            dg3.a(qdVar, qdVar2);
            qd qdVar3 = this.d;
            byte[] s0 = qdVar3.s0(i, qdVar3.b);
            qd qdVar4 = this.d;
            if (((ByteBuffer) qdVar4.c).capacity() > 0) {
                int i2 = qdVar4.b;
                byte[] s02 = qdVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                qdVar4.c = wrap;
                wrap.position(s02.length);
                qdVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new z7d(43, k10.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
