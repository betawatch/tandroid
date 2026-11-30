// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t1d extends BufferedOutputStream {
    public final void a(s1d s1dVar) {
        byte[] bArr;
        write((s1dVar.a ? 128 : 0) | (s1dVar.b ? 64 : 0) | (s1dVar.c ? 32 : 0) | (s1dVar.d ? 16 : 0) | (s1dVar.e & 15));
        byte[] bArr2 = s1dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? ep7.c4 : 255);
        byte[] bArr3 = s1dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & ep7.d4), (byte) (length2 & ep7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & ep7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        ph7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = s1dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & ep7.d4);
        }
        write(bArr6);
    }
}
