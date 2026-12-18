// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jkd extends BufferedOutputStream {
    public final void a(ikd ikdVar) {
        byte[] bArr;
        write((ikdVar.a ? 128 : 0) | (ikdVar.b ? 64 : 0) | (ikdVar.c ? 32 : 0) | (ikdVar.d ? 16 : 0) | (ikdVar.e & 15));
        byte[] bArr2 = ikdVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? v18.c4 : 255);
        byte[] bArr3 = ikdVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & v18.d4), (byte) (length2 & v18.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & v18.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        rs7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = ikdVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & v18.d4);
        }
        write(bArr6);
    }
}
