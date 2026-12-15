// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class aad extends BufferedOutputStream {
    public final void a(z9d z9dVar) {
        byte[] bArr;
        write((z9dVar.a ? 128 : 0) | (z9dVar.b ? 64 : 0) | (z9dVar.c ? 32 : 0) | (z9dVar.d ? 16 : 0) | (z9dVar.e & 15));
        byte[] bArr2 = z9dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? sv7.c4 : 255);
        byte[] bArr3 = z9dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & sv7.d4), (byte) (length2 & sv7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & sv7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        ym7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = z9dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & sv7.d4);
        }
        write(bArr6);
    }
}
