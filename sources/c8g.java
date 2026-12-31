// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c8g extends BufferedOutputStream {
    public final void a(b8g b8gVar) {
        byte[] bArr;
        write((b8gVar.a ? 128 : 0) | (b8gVar.b ? 64 : 0) | (b8gVar.c ? 32 : 0) | (b8gVar.d ? 16 : 0) | (b8gVar.e & 15));
        byte[] bArr2 = b8gVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? ws7.c4 : 255);
        byte[] bArr3 = b8gVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & ws7.d4), (byte) (length2 & ws7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & ws7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        vj7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = b8gVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & ws7.d4);
        }
        write(bArr6);
    }
}
