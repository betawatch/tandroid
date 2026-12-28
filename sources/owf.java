// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class owf extends BufferedOutputStream {
    public final void a(nwf nwfVar) {
        byte[] bArr;
        write((nwfVar.a ? 128 : 0) | (nwfVar.b ? 64 : 0) | (nwfVar.c ? 32 : 0) | (nwfVar.d ? 16 : 0) | (nwfVar.e & 15));
        byte[] bArr2 = nwfVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? yv7.c4 : 255);
        byte[] bArr3 = nwfVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & yv7.d4), (byte) (length2 & yv7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & yv7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        wm7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = nwfVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & yv7.d4);
        }
        write(bArr6);
    }
}
