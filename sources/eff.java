// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class eff {
    public static int[] a;

    public static int a(ArrayList arrayList, hs6 hs6Var) {
        int size = arrayList.size();
        ArrayList arrayList2 = hs6Var.a;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            v9c v9cVar = (v9c) obj;
            v9c v9cVar2 = new v9c();
            v9cVar2.a = v9cVar.a;
            v9cVar2.b = v9cVar.b;
            v9cVar2.c = v9cVar.c;
            v9cVar2.d = new int[v9cVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = v9cVar.d;
                if (i2 < iArr.length) {
                    v9cVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(v9cVar2);
        }
        return hs6Var.b + size;
    }

    public static hs6 b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            vi6.i("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & xw7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            vi6.i("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        hs6 hs6Var = new hs6();
        hs6Var.a = new ArrayList();
        hs6Var.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            v9c v9cVar = new v9c();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            v9cVar.a = i9 & xw7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & xw7.d4;
            v9cVar.b = i11;
            if ((i9 & 16) != 0) {
                vi6.i("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            v9cVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            v9cVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                v9cVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            hs6Var.a.add(v9cVar);
        }
        return hs6Var;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & xw7.d4);
        }
    }
}
