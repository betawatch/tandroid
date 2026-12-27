// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e6f extends BufferedOutputStream {
    public final void a(d6f d6fVar) {
        byte[] bArr;
        write((d6fVar.a ? 128 : 0) | (d6fVar.b ? 64 : 0) | (d6fVar.c ? 32 : 0) | (d6fVar.d ? 16 : 0) | (d6fVar.e & 15));
        byte[] bArr2 = d6fVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? e38.c4 : 255);
        byte[] bArr3 = d6fVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & e38.d4), (byte) (length2 & e38.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & e38.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        zt7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = d6fVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & e38.d4);
        }
        write(bArr6);
    }
}
