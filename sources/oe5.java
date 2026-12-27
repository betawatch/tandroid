// default package

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class oe5 {
    public final String a;
    public final long b;
    public final byte[] c;
    public final byte[] d;
    public final int e;
    public oe5 f;
    public List g;
    public TL_wallet.WalletOnchainGiftAction h;
    public TL_stars.StarGift i;
    public boolean j;
    public hfc k;
    public long l;
    public volatile boolean m;

    public oe5(String str, long j, byte[] bArr, byte[] bArr2, int i) {
        this.a = str;
        this.b = j;
        this.c = bArr;
        this.d = bArr2;
        this.e = i;
    }

    public static oe5 a(lnc lncVar) {
        byte[] bArr;
        int[] iArr;
        knc kncVar = lncVar.init_state;
        re reVar = null;
        if (kncVar != null) {
            byte[] bArr2 = kncVar.code;
            byte[] bArr3 = kncVar.data;
            re b = (bArr2 == null || bArr2.length <= 0) ? null : c8h.b(bArr2);
            if (bArr3 != null && bArr3.length > 0) {
                reVar = c8h.b(bArr3);
            }
            ArrayList arrayList = new ArrayList();
            kzd kzdVar = new kzd();
            arrayList.add(kzdVar);
            ArrayList arrayList2 = new ArrayList();
            if (b != null) {
                arrayList2.add(Integer.valueOf(c8h.a(arrayList, b)));
            }
            if (reVar != null) {
                arrayList2.add(Integer.valueOf(c8h.a(arrayList, reVar)));
            }
            kzdVar.c = new byte[]{(byte) ((((b != null ? 4 : 0) | (reVar != null ? 2 : 0)) << 3) | 4)};
            kzdVar.d = new int[arrayList2.size()];
            int i = 0;
            while (true) {
                iArr = kzdVar.d;
                if (i >= iArr.length) {
                    break;
                }
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            }
            kzdVar.a = iArr.length;
            kzdVar.b = 1;
            int size = arrayList.size();
            int i2 = 1;
            while (i2 < 4 && (size >>> (i2 << 3)) != 0) {
                i2++;
            }
            int size2 = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size2) {
                Object obj = arrayList.get(i4);
                i4++;
                kzd kzdVar2 = (kzd) obj;
                i3 += (kzdVar2.d.length * i2) + kzdVar2.c.length + 2;
            }
            int i5 = 1;
            while (i5 < 4 && (i3 >>> (i5 << 3)) != 0) {
                i5++;
            }
            int max = Math.max(1, i5);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            c8h.d(byteArrayOutputStream, -1242653582, 4);
            byteArrayOutputStream.write(i2 | 64);
            byteArrayOutputStream.write(max);
            c8h.d(byteArrayOutputStream, arrayList.size(), i2);
            c8h.d(byteArrayOutputStream, 1, i2);
            c8h.d(byteArrayOutputStream, 0, i2);
            c8h.d(byteArrayOutputStream, i3, max);
            c8h.d(byteArrayOutputStream, 0, i2);
            int size3 = arrayList.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj2 = arrayList.get(i6);
                i6++;
                kzd kzdVar3 = (kzd) obj2;
                byteArrayOutputStream.write(kzdVar3.a);
                byteArrayOutputStream.write(kzdVar3.b);
                byte[] bArr4 = kzdVar3.c;
                byteArrayOutputStream.write(bArr4, 0, bArr4.length);
                for (int i7 : kzdVar3.d) {
                    c8h.d(byteArrayOutputStream, i7, i2);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (c8h.a == null) {
                int[] iArr2 = new int[256];
                for (int i8 = 0; i8 < 256; i8++) {
                    int i9 = i8;
                    for (int i10 = 0; i10 < 8; i10++) {
                        int i11 = i9 & 1;
                        i9 >>>= 1;
                        if (i11 != 0) {
                            i9 ^= -2097792136;
                        }
                    }
                    iArr2[i8] = i9;
                }
                c8h.a = iArr2;
            }
            int i12 = -1;
            for (byte b2 : byteArray) {
                i12 = (i12 >>> 8) ^ c8h.a[(b2 ^ i12) & q28.d4];
            }
            int i13 = ~i12;
            byte[] bArr5 = new byte[byteArray.length + 4];
            System.arraycopy(byteArray, 0, bArr5, 0, byteArray.length);
            bArr5[byteArray.length] = (byte) i13;
            bArr5[byteArray.length + 1] = (byte) (i13 >>> 8);
            bArr5[byteArray.length + 2] = (byte) (i13 >>> 16);
            bArr5[byteArray.length + 3] = (byte) (i13 >>> 24);
            bArr = bArr5;
        } else {
            bArr = null;
        }
        return new oe5(lncVar.destination, lncVar.value, lncVar.body, bArr, lncVar.mode);
    }

    public static oe5 b(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty() || arrayList.size() > 255) {
            no6.j("Invalid prepared message count");
            return null;
        }
        if (arrayList.size() == 1) {
            return a((lnc) arrayList.get(0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oe5 a = a((lnc) obj);
            arrayList2.add(a);
            j += a.b;
        }
        oe5 oe5Var = (oe5) arrayList2.get(0);
        oe5 oe5Var2 = new oe5(oe5Var.a, j, oe5Var.c, oe5Var.d, oe5Var.e);
        oe5Var2.g = DesugarCollections.unmodifiableList(arrayList2);
        return oe5Var2;
    }
}
