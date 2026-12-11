// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class u7d extends BufferedOutputStream {
    public final void a(t7d t7dVar) {
        byte[] bArr;
        write((t7dVar.a ? 128 : 0) | (t7dVar.b ? 64 : 0) | (t7dVar.c ? 32 : 0) | (t7dVar.d ? 16 : 0) | (t7dVar.e & 15));
        byte[] bArr2 = t7dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? ru7.c4 : 255);
        byte[] bArr3 = t7dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & ru7.d4), (byte) (length2 & ru7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & ru7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        xl7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = t7dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & ru7.d4);
        }
        write(bArr6);
    }
}
