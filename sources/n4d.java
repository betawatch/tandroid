// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n4d extends BufferedOutputStream {
    public final void a(m4d m4dVar) {
        byte[] bArr;
        write((m4dVar.a ? 128 : 0) | (m4dVar.b ? 64 : 0) | (m4dVar.c ? 32 : 0) | (m4dVar.d ? 16 : 0) | (m4dVar.e & 15));
        byte[] bArr2 = m4dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? nr7.c4 : 255);
        byte[] bArr3 = m4dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & nr7.d4), (byte) (length2 & nr7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & nr7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        tj7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = m4dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & nr7.d4);
        }
        write(bArr6);
    }
}
