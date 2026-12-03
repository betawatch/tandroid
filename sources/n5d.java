// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class n5d extends BufferedOutputStream {
    public final void a(m5d m5dVar) {
        byte[] bArr;
        write((m5dVar.a ? 128 : 0) | (m5dVar.b ? 64 : 0) | (m5dVar.c ? 32 : 0) | (m5dVar.d ? 16 : 0) | (m5dVar.e & 15));
        byte[] bArr2 = m5dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? es7.c4 : 255);
        byte[] bArr3 = m5dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & es7.d4), (byte) (length2 & es7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & es7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        nk7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = m5dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & es7.d4);
        }
        write(bArr6);
    }
}
