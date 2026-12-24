// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hdd extends BufferedOutputStream {
    public final void a(gdd gddVar) {
        byte[] bArr;
        write((gddVar.a ? 128 : 0) | (gddVar.b ? 64 : 0) | (gddVar.c ? 32 : 0) | (gddVar.d ? 16 : 0) | (gddVar.e & 15));
        byte[] bArr2 = gddVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? xw7.c4 : 255);
        byte[] bArr3 = gddVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & xw7.d4), (byte) (length2 & xw7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & xw7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        co7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = gddVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & xw7.d4);
        }
        write(bArr6);
    }
}
