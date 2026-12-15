// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class qcf {
    public static int[] a;

    public static int a(ArrayList arrayList, qd qdVar) {
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) qdVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            e7c e7cVar = (e7c) obj;
            e7c e7cVar2 = new e7c();
            e7cVar2.a = e7cVar.a;
            e7cVar2.b = e7cVar.b;
            e7cVar2.c = e7cVar.c;
            e7cVar2.d = new int[e7cVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = e7cVar.d;
                if (i2 < iArr.length) {
                    e7cVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(e7cVar2);
        }
        return qdVar.b + size;
    }

    public static qd b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            hi6.j("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & sv7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            hi6.j("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        qd qdVar = new qd((byte) 18, false);
        qdVar.c = new ArrayList();
        qdVar.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            e7c e7cVar = new e7c();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            e7cVar.a = i9 & sv7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & sv7.d4;
            e7cVar.b = i11;
            if ((i9 & 16) != 0) {
                hi6.j("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            e7cVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            e7cVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                e7cVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ((ArrayList) qdVar.c).add(e7cVar);
        }
        return qdVar;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & sv7.d4);
        }
    }
}
