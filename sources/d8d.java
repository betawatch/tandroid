// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d8d extends BufferedOutputStream {
    public final void a(c8d c8dVar) {
        byte[] bArr;
        write((c8dVar.a ? 128 : 0) | (c8dVar.b ? 64 : 0) | (c8dVar.c ? 32 : 0) | (c8dVar.d ? 16 : 0) | (c8dVar.e & 15));
        byte[] bArr2 = c8dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? dv7.c4 : 255);
        byte[] bArr3 = c8dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & dv7.d4), (byte) (length2 & dv7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & dv7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        km7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = c8dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & dv7.d4);
        }
        write(bArr6);
    }
}
