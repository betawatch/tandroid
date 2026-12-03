// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sb8 extends j5d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public ld d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean j0;
        boolean z;
        int i;
        int i2;
        ld ldVar = new ld(bArr.length + 1, (byte) 3);
        ldVar.o0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            j0 = ldVar.j0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (j0) {
                int i4 = i3 / 8;
                ((ByteBuffer) ldVar.c).put(i4, (byte) (ldVar.g0(i4) & (~(1 << (i3 % 8)))));
            }
            int p0 = ldVar.p0(iArr, 2);
            if (p0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (ldVar.g0(i5) & 255) + ((ldVar.g0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g0) << 3;
                if (g0 == 0) {
                    z = true;
                    i = ldVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        j0 = true;
                    }
                    if (j0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (p0 == 1) {
                tm4 tm4Var = tm4.e;
                om4 om4Var = om4.e;
                while (true) {
                    int p = tm4Var.p(ldVar, iArr);
                    if (p == 256) {
                        break;
                    }
                    if (p < 0 || p > 255) {
                        uf3.e(ldVar, iArr, p);
                        uf3.c(ldVar, iArr, om4Var);
                    }
                }
            } else {
                if (p0 != 2) {
                    throw new s40(String.format("[%s] Bad compression type '11' at the bit index '%d'.", sb8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                uq[] uqVarArr = new uq[2];
                uf3.d(ldVar, iArr, uqVarArr);
                uq uqVar = uqVarArr[0];
                uq uqVar2 = uqVarArr[1];
                while (true) {
                    int p2 = uqVar.p(ldVar, iArr);
                    if (p2 == 256) {
                        break;
                    }
                    if (p2 < 0 || p2 > 255) {
                        uf3.e(ldVar, iArr, p2);
                        uf3.c(ldVar, iArr, uqVar2);
                    }
                }
            }
            z = false;
            i = ldVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (j0) {
                zArr[0] = true;
            }
        } while (!j0);
        if (zArr[0]) {
            return ldVar.s0(0, np8.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            ldVar.n0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return ldVar.s0(0, ((i7 + 2) / 8) + 1);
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
            throw new i5d(42, z00.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        ld ldVar = new ld(bArr.length + 4, (byte) 3);
        ldVar.o0(bArr);
        ldVar.o0(e);
        ld ldVar2 = this.d;
        if (ldVar2 == null) {
            ldVar2 = new ld(0, (byte) 3);
            this.d = ldVar2;
        }
        int i = ldVar2.b;
        try {
            tf3.a(ldVar, ldVar2);
            ld ldVar3 = this.d;
            byte[] s0 = ldVar3.s0(i, ldVar3.b);
            ld ldVar4 = this.d;
            if (((ByteBuffer) ldVar4.c).capacity() > 0) {
                int i2 = ldVar4.b;
                byte[] s02 = ldVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                ldVar4.c = wrap;
                wrap.position(s02.length);
                ldVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new i5d(43, z00.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
