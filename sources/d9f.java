// default package

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class d9f {
    public static int[] a;

    public static int a(ArrayList arrayList, rd rdVar) {
        int size = arrayList.size();
        ArrayList arrayList2 = (ArrayList) rdVar.c;
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList2.get(i);
            i++;
            o4c o4cVar = (o4c) obj;
            o4c o4cVar2 = new o4c();
            o4cVar2.a = o4cVar.a;
            o4cVar2.b = o4cVar.b;
            o4cVar2.c = o4cVar.c;
            o4cVar2.d = new int[o4cVar.d.length];
            int i2 = 0;
            while (true) {
                int[] iArr = o4cVar.d;
                if (i2 < iArr.length) {
                    o4cVar2.d[i2] = iArr[i2] + size;
                    i2++;
                }
            }
            arrayList.add(o4cVar2);
        }
        return rdVar.b + size;
    }

    public static rd b(byte[] bArr) {
        if (c(0, 4, bArr) != -1242653582) {
            eg6.i("Unsupported BOC");
            return null;
        }
        int i = bArr[4];
        boolean z = (i & 128) != 0;
        int i2 = i & 7;
        int i3 = bArr[5] & yt7.d4;
        int c = c(6, i2, bArr);
        int i4 = 6 + i2;
        int c2 = c(i4, i2, bArr);
        int i5 = i4 + i2 + i2 + i3;
        if (c2 != 1) {
            eg6.i("Expected one root cell");
            return null;
        }
        int c3 = c(i5, i2, bArr);
        int i6 = i5 + i2;
        if (z) {
            i6 += i3 * c;
        }
        rd rdVar = new rd((byte) 18, false);
        rdVar.c = new ArrayList();
        rdVar.b = c3;
        for (int i7 = 0; i7 < c; i7++) {
            o4c o4cVar = new o4c();
            int i8 = i6 + 1;
            int i9 = bArr[i6];
            o4cVar.a = i9 & yt7.d4;
            int i10 = i6 + 2;
            int i11 = bArr[i8] & yt7.d4;
            o4cVar.b = i11;
            if ((i9 & 16) != 0) {
                eg6.i("Cells with cached hashes are not supported");
                return null;
            }
            int i12 = i9 & 7;
            int i13 = (i11 + 1) / 2;
            byte[] bArr2 = new byte[i13];
            o4cVar.c = bArr2;
            System.arraycopy(bArr, i10, bArr2, 0, i13);
            i6 = i10 + i13;
            o4cVar.d = new int[i12];
            for (int i14 = 0; i14 < i12; i14++) {
                o4cVar.d[i14] = c(i6, i2, bArr);
                i6 += i2;
            }
            ((ArrayList) rdVar.c).add(o4cVar);
        }
        return rdVar;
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
            byteArrayOutputStream.write((i >>> (i3 << 3)) & yt7.d4);
        }
    }
}
