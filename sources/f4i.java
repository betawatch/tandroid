// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class f4i {
    public static int[] a;

    public static int a(ArrayList arrayList, ls6 ls6Var) {
        int size = arrayList.size();
        ArrayList arrayList2 = ls6Var.a;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            yue yueVar = (yue) obj;
            yue yueVar2 = new yue();
            yueVar2.a = yueVar.a;
            yueVar2.b = yueVar.b;
            yueVar2.c = yueVar.c;
            yueVar2.d = new int[yueVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = yueVar.d;
                if (i2 < iArr.length) {
                    yueVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(yueVar2);
        }
        return ls6Var.b + size;
    }

    public static ls6 b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            ej6.j("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & ex7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            ej6.j("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        ls6 ls6Var = new ls6();
        ls6Var.a = new ArrayList();
        ls6Var.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            yue yueVar = new yue();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            yueVar.a = i9 & ex7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & ex7.d4;
            yueVar.b = i11;
            if ((i9 & 16) != 0) {
                ej6.j("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            yueVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            yueVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                yueVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ls6Var.a.add(yueVar);
        }
        return ls6Var;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & ex7.d4);
        }
    }
}
