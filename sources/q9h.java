// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class q9h {
    public static int[] a;

    public static int a(ArrayList arrayList, cy6 cy6Var) {
        int size = arrayList.size();
        ArrayList arrayList2 = cy6Var.a;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            w0e w0eVar = (w0e) obj;
            w0e w0eVar2 = new w0e();
            w0eVar2.a = w0eVar.a;
            w0eVar2.b = w0eVar.b;
            w0eVar2.c = w0eVar.c;
            w0eVar2.d = new int[w0eVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = w0eVar.d;
                if (i2 < iArr.length) {
                    w0eVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(w0eVar2);
        }
        return cy6Var.b + size;
    }

    public static cy6 b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            po6.j("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & e38.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            po6.j("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        cy6 cy6Var = new cy6();
        cy6Var.a = new ArrayList();
        cy6Var.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            w0e w0eVar = new w0e();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            w0eVar.a = i9 & e38.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & e38.d4;
            w0eVar.b = i11;
            if ((i9 & 16) != 0) {
                po6.j("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            w0eVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            w0eVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                w0eVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            cy6Var.a.add(w0eVar);
        }
        return cy6Var;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & e38.d4);
        }
    }
}
