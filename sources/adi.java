// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class adi {
    public static int[] a;

    public static int a(ArrayList arrayList, so6 so6Var) {
        int size = arrayList.size();
        ArrayList arrayList2 = so6Var.a;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            u3f u3fVar = (u3f) obj;
            u3f u3fVar2 = new u3f();
            u3fVar2.a = u3fVar.a;
            u3fVar2.b = u3fVar.b;
            u3fVar2.c = u3fVar.c;
            u3fVar2.d = new int[u3fVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = u3fVar.d;
                if (i2 < iArr.length) {
                    u3fVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(u3fVar2);
        }
        return so6Var.b + size;
    }

    public static so6 b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            qf6.j("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & ws7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            qf6.j("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        so6 so6Var = new so6();
        so6Var.a = new ArrayList();
        so6Var.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            u3f u3fVar = new u3f();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            u3fVar.a = i9 & ws7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & ws7.d4;
            u3fVar.b = i11;
            if ((i9 & 16) != 0) {
                qf6.j("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            u3fVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            u3fVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                u3fVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            so6Var.a.add(u3fVar);
        }
        return so6Var;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & ws7.d4);
        }
    }
}
