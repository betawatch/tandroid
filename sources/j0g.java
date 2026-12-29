// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j0g extends BufferedOutputStream {
    public final void a(i0g i0gVar) {
        byte[] bArr;
        write((i0gVar.a ? 128 : 0) | (i0gVar.b ? 64 : 0) | (i0gVar.c ? 32 : 0) | (i0gVar.d ? 16 : 0) | (i0gVar.e & 15));
        byte[] bArr2 = i0gVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? ex7.c4 : 255);
        byte[] bArr3 = i0gVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & ex7.d4), (byte) (length2 & ex7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & ex7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        bo7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = i0gVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & ex7.d4);
        }
        write(bArr6);
    }
}
