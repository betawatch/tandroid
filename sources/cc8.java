// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cc8 extends z7g {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public pe d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean H;
        boolean z;
        int i;
        int i2;
        pe peVar = new pe(bArr.length + 1, (byte) 3);
        peVar.S(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            H = peVar.H(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (H) {
                int i4 = i3 / 8;
                ((ByteBuffer) peVar.c).put(i4, (byte) (peVar.B(i4) & (~(1 << (i3 % 8)))));
            }
            int U = peVar.U(iArr, 2);
            if (U == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int B = (peVar.B(i5) & 255) + ((peVar.B(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + B) << 3;
                if (B == 0) {
                    z = true;
                    i = peVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        H = true;
                    }
                    if (H && z) {
                        zArr[0] = true;
                    }
                }
            } else if (U == 1) {
                hm4 hm4Var = hm4.e;
                cm4 cm4Var = cm4.e;
                while (true) {
                    int q = hm4Var.q(peVar, iArr);
                    if (q == 256) {
                        break;
                    }
                    if (q < 0 || q > 255) {
                        pf3.e(peVar, iArr, q);
                        pf3.c(peVar, iArr, cm4Var);
                    }
                }
            } else {
                if (U != 2) {
                    throw new t50(String.format("[%s] Bad compression type '11' at the bit index '%d'.", cc8.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                wr[] wrVarArr = new wr[2];
                pf3.d(peVar, iArr, wrVarArr);
                wr wrVar = wrVarArr[0];
                wr wrVar2 = wrVarArr[1];
                while (true) {
                    int q2 = wrVar.q(peVar, iArr);
                    if (q2 == 256) {
                        break;
                    }
                    if (q2 < 0 || q2 > 255) {
                        pf3.e(peVar, iArr, q2);
                        pf3.c(peVar, iArr, wrVar2);
                    }
                }
            }
            z = false;
            i = peVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (H) {
                zArr[0] = true;
            }
        } while (!H);
        if (zArr[0]) {
            return peVar.X(0, qp8.h(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            peVar.R(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return peVar.X(0, ((i7 + 2) / 8) + 1);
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
            throw new y7g(42, c50.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        pe peVar = new pe(bArr.length + 4, (byte) 3);
        peVar.S(bArr);
        peVar.S(e);
        pe peVar2 = this.d;
        if (peVar2 == null) {
            peVar2 = new pe(0, (byte) 3);
            this.d = peVar2;
        }
        int i = peVar2.b;
        try {
            of3.a(peVar, peVar2);
            pe peVar3 = this.d;
            byte[] X = peVar3.X(i, peVar3.b);
            pe peVar4 = this.d;
            if (((ByteBuffer) peVar4.c).capacity() > 0) {
                int i2 = peVar4.b;
                byte[] X2 = peVar4.X(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(X2);
                peVar4.c = wrap;
                wrap.position(X2.length);
                peVar4.b = X2.length;
            }
            return X;
        } catch (Exception e2) {
            throw new y7g(43, c50.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
