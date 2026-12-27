// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p4f extends BufferedOutputStream {
    public final void a(o4f o4fVar) {
        byte[] bArr;
        write((o4fVar.a ? 128 : 0) | (o4fVar.b ? 64 : 0) | (o4fVar.c ? 32 : 0) | (o4fVar.d ? 16 : 0) | (o4fVar.e & 15));
        byte[] bArr2 = o4fVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? q28.c4 : 255);
        byte[] bArr3 = o4fVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & q28.d4), (byte) (length2 & q28.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & q28.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        lt7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = o4fVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & q28.d4);
        }
        write(bArr6);
    }
}
