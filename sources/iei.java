// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class iei {
    public static int[] a;

    public static int a(ArrayList arrayList, qr0 qr0Var) {
        int size = arrayList.size();
        ArrayList arrayList2 = qr0Var.a;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            y3f y3fVar = (y3f) obj;
            y3f y3fVar2 = new y3f();
            y3fVar2.a = y3fVar.a;
            y3fVar2.b = y3fVar.b;
            y3fVar2.c = y3fVar.c;
            y3fVar2.d = new int[y3fVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = y3fVar.d;
                if (i2 < iArr.length) {
                    y3fVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(y3fVar2);
        }
        return qr0Var.b + size;
    }

    public static qr0 b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            ld6.l("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & jq7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            ld6.l("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        qr0 qr0Var = new qr0();
        qr0Var.a = new ArrayList();
        qr0Var.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            y3f y3fVar = new y3f();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            y3fVar.a = i9 & jq7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & jq7.d4;
            y3fVar.b = i11;
            if ((i9 & 16) != 0) {
                ld6.l("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            y3fVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            y3fVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                y3fVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            qr0Var.a.add(y3fVar);
        }
        return qr0Var;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & jq7.d4);
        }
    }
}
