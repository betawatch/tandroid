// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class g7f {
    public static int[] a;

    public static int a(ArrayList arrayList, md mdVar) {
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) mdVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            s2c s2cVar = (s2c) obj;
            s2c s2cVar2 = new s2c();
            s2cVar2.a = s2cVar.a;
            s2cVar2.b = s2cVar.b;
            s2cVar2.c = s2cVar.c;
            s2cVar2.d = new int[s2cVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = s2cVar.d;
                if (i2 < iArr.length) {
                    s2cVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(s2cVar2);
        }
        return mdVar.b + size;
    }

    public static md b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            pf6.i("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & es7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            pf6.i("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        md mdVar = new md((byte) 18, false);
        mdVar.c = new ArrayList();
        mdVar.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            s2c s2cVar = new s2c();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            s2cVar.a = i9 & es7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & es7.d4;
            s2cVar.b = i11;
            if ((i9 & 16) != 0) {
                pf6.i("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            s2cVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            s2cVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                s2cVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ((ArrayList) mdVar.c).add(s2cVar);
        }
        return mdVar;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & es7.d4);
        }
    }
}
