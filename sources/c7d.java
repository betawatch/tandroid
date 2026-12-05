// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c7d extends BufferedOutputStream {
    public final void a(b7d b7dVar) {
        byte[] bArr;
        write((b7dVar.a ? 128 : 0) | (b7dVar.b ? 64 : 0) | (b7dVar.c ? 32 : 0) | (b7dVar.d ? 16 : 0) | (b7dVar.e & 15));
        byte[] bArr2 = b7dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? rt7.c4 : 255);
        byte[] bArr3 = b7dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & rt7.d4), (byte) (length2 & rt7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & rt7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        yk7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = b7dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & rt7.d4);
        }
        write(bArr6);
    }
}
