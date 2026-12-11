// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class iaf {
    public static int[] a;

    public static int a(ArrayList arrayList, pd pdVar) {
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) pdVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            c5c c5cVar = (c5c) obj;
            c5c c5cVar2 = new c5c();
            c5cVar2.a = c5cVar.a;
            c5cVar2.b = c5cVar.b;
            c5cVar2.c = c5cVar.c;
            c5cVar2.d = new int[c5cVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = c5cVar.d;
                if (i2 < iArr.length) {
                    c5cVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(c5cVar2);
        }
        return pdVar.b + size;
    }

    public static pd b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            ih6.i("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & ru7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            ih6.i("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        pd pdVar = new pd((byte) 18, false);
        pdVar.c = new ArrayList();
        pdVar.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            c5c c5cVar = new c5c();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            c5cVar.a = i9 & ru7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & ru7.d4;
            c5cVar.b = i11;
            if ((i9 & 16) != 0) {
                ih6.i("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            c5cVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            c5cVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                c5cVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ((ArrayList) pdVar.c).add(c5cVar);
        }
        return pdVar;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & ru7.d4);
        }
    }
}
