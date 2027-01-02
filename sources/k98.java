// default package

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k98 extends t7g {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public pe d;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean u0;
        boolean z;
        int i;
        int i2;
        pe peVar = new pe(bArr.length + 1, (byte) 3);
        peVar.K0(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            u0 = peVar.u0(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (u0) {
                int i4 = i3 / 8;
                ((ByteBuffer) peVar.c).put(i4, (byte) (peVar.h0(i4) & (~(1 << (i3 % 8)))));
            }
            int O0 = peVar.O0(iArr, 2);
            if (O0 == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int h0 = (peVar.h0(i5) & 255) + ((peVar.h0(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + h0) << 3;
                if (h0 == 0) {
                    z = true;
                    i = peVar.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        u0 = true;
                    }
                    if (u0 && z) {
                        zArr[0] = true;
                    }
                }
            } else if (O0 == 1) {
                ok4 ok4Var = ok4.e;
                jk4 jk4Var = jk4.e;
                while (true) {
                    int r = ok4Var.r(peVar, iArr);
                    if (r == 256) {
                        break;
                    }
                    if (r < 0 || r > 255) {
                        le3.e(peVar, iArr, r);
                        le3.c(peVar, iArr, jk4Var);
                    }
                }
            } else {
                if (O0 != 2) {
                    throw new s50(String.format("[%s] Bad compression type '11' at the bit index '%d'.", k98.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                wr[] wrVarArr = new wr[2];
                le3.d(peVar, iArr, wrVarArr);
                wr wrVar = wrVarArr[0];
                wr wrVar2 = wrVarArr[1];
                while (true) {
                    int r2 = wrVar.r(peVar, iArr);
                    if (r2 == 256) {
                        break;
                    }
                    if (r2 < 0 || r2 > 255) {
                        le3.e(peVar, iArr, r2);
                        le3.c(peVar, iArr, wrVar2);
                    }
                }
            }
            z = false;
            i = peVar.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (u0) {
                zArr[0] = true;
            }
        } while (!u0);
        if (zArr[0]) {
            return peVar.W0(0, qm8.h(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            peVar.J0(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return peVar.W0(0, ((i7 + 2) / 8) + 1);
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
            throw new s7g(42, b50.i("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) {
        pe peVar = new pe(bArr.length + 4, (byte) 3);
        peVar.K0(bArr);
        peVar.K0(e);
        pe peVar2 = this.d;
        if (peVar2 == null) {
            peVar2 = new pe(0, (byte) 3);
            this.d = peVar2;
        }
        int i = peVar2.b;
        try {
            ke3.a(peVar, peVar2);
            pe peVar3 = this.d;
            byte[] W0 = peVar3.W0(i, peVar3.b);
            pe peVar4 = this.d;
            if (((ByteBuffer) peVar4.c).capacity() > 0) {
                int i2 = peVar4.b;
                byte[] W02 = peVar4.W0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(W02);
                peVar4.c = wrap;
                wrap.position(W02.length);
                peVar4.b = W02.length;
            }
            return W0;
        } catch (Exception e2) {
            throw new s7g(43, b50.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
