// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class v3f {
    public static int[] a;

    public static int a(ArrayList arrayList, ee eeVar) {
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) eeVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            uzb uzbVar = (uzb) obj;
            uzb uzbVar2 = new uzb();
            uzbVar2.a = uzbVar.a;
            uzbVar2.b = uzbVar.b;
            uzbVar2.c = uzbVar.c;
            uzbVar2.d = new int[uzbVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = uzbVar.d;
                if (i2 < iArr.length) {
                    uzbVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(uzbVar2);
        }
        return eeVar.b + size;
    }

    public static ee b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            no5.i("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & op7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            no5.i("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        ee eeVar = new ee((byte) 19, false);
        eeVar.c = new ArrayList();
        eeVar.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            uzb uzbVar = new uzb();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            uzbVar.a = i9 & op7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & op7.d4;
            uzbVar.b = i11;
            if ((i9 & 16) != 0) {
                no5.i("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            uzbVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            uzbVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                uzbVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ((ArrayList) eeVar.c).add(uzbVar);
        }
        return eeVar;
    }

    public static int c(int i, int i2, byte[] bArr) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 << 8) | (bArr[i + i4] & 255);
        }
        return i3;
    }

    public static void d(ByteArrayOutputStream byteArrayOutputStream, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            byteArrayOutputStream.write((i >>> (i3 << 3)) & op7.d4);
        }
    }
}
