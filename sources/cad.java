// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cad extends BufferedOutputStream {
    public final void a(bad badVar) {
        byte[] bArr;
        write((badVar.a ? 128 : 0) | (badVar.b ? 64 : 0) | (badVar.c ? 32 : 0) | (badVar.d ? 16 : 0) | (badVar.e & 15));
        byte[] bArr2 = badVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? uv7.c4 : 255);
        byte[] bArr3 = badVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & uv7.d4), (byte) (length2 & uv7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & uv7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        an7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = badVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & uv7.d4);
        }
        write(bArr6);
    }
}
