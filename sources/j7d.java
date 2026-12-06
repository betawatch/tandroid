// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class j7d extends BufferedOutputStream {
    public final void a(i7d i7dVar) {
        byte[] bArr;
        write((i7dVar.a ? 128 : 0) | (i7dVar.b ? 64 : 0) | (i7dVar.c ? 32 : 0) | (i7dVar.d ? 16 : 0) | (i7dVar.e & 15));
        byte[] bArr2 = i7dVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? yt7.c4 : 255);
        byte[] bArr3 = i7dVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & yt7.d4), (byte) (length2 & yt7.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & yt7.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        el7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = i7dVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & yt7.d4);
        }
        write(bArr6);
    }
}
