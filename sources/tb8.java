// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tb8 extends k5d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public md d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean j0;
        boolean z;
        int i;
        int i2;
        md mdVar = new md(bArr.length + 1, (byte) 3);
        mdVar.o0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            j0 = mdVar.j0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (j0) {
                int i4 = i3 / 8;
                ((ByteBuffer) mdVar.c).put(i4, (byte) (mdVar.g0(i4) & (~(1 << (i3 % 8)))));
            }
            int p0 = mdVar.p0(iArr, 2);
            if (p0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (mdVar.g0(i5) & 255) + ((mdVar.g0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g0) << 3;
                if (g0 == 0) {
                    z = true;
                    i = mdVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        j0 = true;
                    }
                    if (j0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (p0 == 1) {
                um4 um4Var = um4.e;
                pm4 pm4Var = pm4.e;
                while (true) {
                    int p = um4Var.p(mdVar, iArr);
                    if (p == 256) {
                        break;
                    }
                    if (p < 0 || p > 255) {
                        vf3.e(mdVar, iArr, p);
                        vf3.c(mdVar, iArr, pm4Var);
                    }
                }
            } else {
                if (p0 != 2) {
                    throw new t40(String.format("[%s] Bad compression type '11' at the bit index '%d'.", tb8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                vq[] vqVarArr = new vq[2];
                vf3.d(mdVar, iArr, vqVarArr);
                vq vqVar = vqVarArr[0];
                vq vqVar2 = vqVarArr[1];
                while (true) {
                    int p2 = vqVar.p(mdVar, iArr);
                    if (p2 == 256) {
                        break;
                    }
                    if (p2 < 0 || p2 > 255) {
                        vf3.e(mdVar, iArr, p2);
                        vf3.c(mdVar, iArr, vqVar2);
                    }
                }
            }
            z = false;
            i = mdVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (j0) {
                zArr[0] = true;
            }
        } while (!j0);
        if (zArr[0]) {
            return mdVar.s0(0, op8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            mdVar.n0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return mdVar.s0(0, ((i7 + 2) / 8) + 1);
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
            throw new j5d(42, a10.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        md mdVar = new md(bArr.length + 4, (byte) 3);
        mdVar.o0(bArr);
        mdVar.o0(e);
        md mdVar2 = this.d;
        if (mdVar2 == null) {
            mdVar2 = new md(0, (byte) 3);
            this.d = mdVar2;
        }
        int i = mdVar2.b;
        try {
            uf3.a(mdVar, mdVar2);
            md mdVar3 = this.d;
            byte[] s0 = mdVar3.s0(i, mdVar3.b);
            md mdVar4 = this.d;
            if (((ByteBuffer) mdVar4.c).capacity() > 0) {
                int i2 = mdVar4.b;
                byte[] s02 = mdVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                mdVar4.c = wrap;
                wrap.position(s02.length);
                mdVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new j5d(43, a10.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
