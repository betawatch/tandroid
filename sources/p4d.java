// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class p4d extends BufferedOutputStream {
    public final void a(o4d o4dVar) {
        byte[] bArr;
        write((o4dVar.a ? 128 : 0) | (o4dVar.b ? 64 : 0) | (o4dVar.c ? 32 : 0) | (o4dVar.d ? 16 : 0) | (o4dVar.e & 15));
        byte[] bArr2 = o4dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? or7.c4 : 255);
        byte[] bArr3 = o4dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & or7.d4), (byte) (length2 & or7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & or7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        tj7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = o4dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & or7.d4);
        }
        write(bArr6);
    }
}
