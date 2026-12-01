// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class h6f {
    public static int[] a;

    public static int a(ArrayList arrayList, dd ddVar) {
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) ddVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            x1c x1cVar = (x1c) obj;
            x1c x1cVar2 = new x1c();
            x1cVar2.a = x1cVar.a;
            x1cVar2.b = x1cVar.b;
            x1cVar2.c = x1cVar.c;
            x1cVar2.d = new int[x1cVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = x1cVar.d;
                if (i2 < iArr.length) {
                    x1cVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(x1cVar2);
        }
        return ddVar.b + size;
    }

    public static dd b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            ue6.j("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & nr7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            ue6.j("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        dd ddVar = new dd((byte) 19, false);
        ddVar.c = new ArrayList();
        ddVar.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            x1c x1cVar = new x1c();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            x1cVar.a = i9 & nr7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & nr7.d4;
            x1cVar.b = i11;
            if ((i9 & 16) != 0) {
                ue6.j("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            x1cVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            x1cVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                x1cVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ((ArrayList) ddVar.c).add(x1cVar);
        }
        return ddVar;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & nr7.d4);
        }
    }
}
