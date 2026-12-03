// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m5d extends BufferedOutputStream {
    public final void a(l5d l5dVar) {
        byte[] bArr;
        write((l5dVar.a ? 128 : 0) | (l5dVar.b ? 64 : 0) | (l5dVar.c ? 32 : 0) | (l5dVar.d ? 16 : 0) | (l5dVar.e & 15));
        byte[] bArr2 = l5dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? ds7.c4 : 255);
        byte[] bArr3 = l5dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & ds7.d4), (byte) (length2 & ds7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & ds7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        mk7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = l5dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & ds7.d4);
        }
        write(bArr6);
    }
}
