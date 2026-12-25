// default package

import java.io.BufferedOutputStream;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qld extends BufferedOutputStream {
    public final void a(pld pldVar) {
        byte[] bArr;
        write((pldVar.a ? 128 : 0) | (pldVar.b ? 64 : 0) | (pldVar.c ? 32 : 0) | (pldVar.d ? 16 : 0) | (pldVar.e & 15));
        byte[] bArr2 = pldVar.g;
        int length = bArr2 == null ? 0 : bArr2.length;
        write(length <= 125 ? length | 128 : length <= 65535 ? v28.c4 : 255);
        byte[] bArr3 = pldVar.g;
        int length2 = bArr3 == null ? 0 : bArr3.length;
        if (length2 > 125) {
            if (length2 <= 65535) {
                bArr = new byte[]{(byte) ((length2 >> 8) & v28.d4), (byte) (length2 & v28.d4)};
            } else {
                bArr = new byte[8];
                for (int i = 7; i >= 0; i--) {
                    bArr[i] = (byte) (length2 & v28.d4);
                    length2 >>>= 8;
                }
            }
            write(bArr);
        }
        byte[] bArr4 = new byte[4];
        pt7.a.nextBytes(bArr4);
        write(bArr4);
        byte[] bArr5 = pldVar.g;
        if (bArr5 == null) {
            return;
        }
        byte[] bArr6 = new byte[bArr5.length];
        for (int i2 = 0; i2 < bArr5.length; i2++) {
            bArr6[i2] = (byte) ((bArr5[i2] ^ bArr4[i2 % 4]) & v28.d4);
        }
        write(bArr6);
    }
}
