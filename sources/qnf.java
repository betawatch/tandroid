// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class qnf {
    public static int[] a;

    public static int a(ArrayList arrayList, zw6 zw6Var) {
        int size = arrayList.size();
        ArrayList arrayList2 = zw6Var.a;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            nfc nfcVar = (nfc) obj;
            nfc nfcVar2 = new nfc();
            nfcVar2.a = nfcVar.a;
            nfcVar2.b = nfcVar.b;
            nfcVar2.c = nfcVar.c;
            nfcVar2.d = new int[nfcVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = nfcVar.d;
                if (i2 < iArr.length) {
                    nfcVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(nfcVar2);
        }
        return zw6Var.b + size;
    }

    public static zw6 b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            nn6.k("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & v18.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            nn6.k("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        zw6 zw6Var = new zw6();
        zw6Var.a = new ArrayList();
        zw6Var.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            nfc nfcVar = new nfc();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            nfcVar.a = i9 & v18.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & v18.d4;
            nfcVar.b = i11;
            if ((i9 & 16) != 0) {
                nn6.k("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            nfcVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            nfcVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                nfcVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            zw6Var.a.add(nfcVar);
        }
        return zw6Var;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & v18.d4);
        }
    }
}
