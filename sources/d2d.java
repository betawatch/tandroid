// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d2d extends BufferedOutputStream {
    public final void a(c2d c2dVar) {
        byte[] bArr;
        write((c2dVar.a ? 128 : 0) | (c2dVar.b ? 64 : 0) | (c2dVar.c ? 32 : 0) | (c2dVar.d ? 16 : 0) | (c2dVar.e & 15));
        byte[] bArr2 = c2dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? op7.c4 : 255);
        byte[] bArr3 = c2dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & op7.d4), (byte) (length2 & op7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & op7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        li7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = c2dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & op7.d4);
        }
        write(bArr6);
    }
}
