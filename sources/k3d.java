// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class k3d extends BufferedOutputStream {
    public final void a(j3d j3dVar) {
        byte[] bArr;
        write((j3dVar.a ? 128 : 0) | (j3dVar.b ? 64 : 0) | (j3dVar.c ? 32 : 0) | (j3dVar.d ? 16 : 0) | (j3dVar.e & 15));
        byte[] bArr2 = j3dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? lq7.c4 : 255);
        byte[] bArr3 = j3dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & lq7.d4), (byte) (length2 & lq7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & lq7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        si7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = j3dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & lq7.d4);
        }
        write(bArr6);
    }
}
