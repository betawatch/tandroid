// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p9d extends BufferedOutputStream {
    public final void a(o9d o9dVar) {
        byte[] bArr;
        write((o9dVar.a ? 128 : 0) | (o9dVar.b ? 64 : 0) | (o9dVar.c ? 32 : 0) | (o9dVar.d ? 16 : 0) | (o9dVar.e & 15));
        byte[] bArr2 = o9dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? ov7.c4 : 255);
        byte[] bArr3 = o9dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & ov7.d4), (byte) (length2 & ov7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & ov7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        um7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = o9dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & ov7.d4);
        }
        write(bArr6);
    }
}
