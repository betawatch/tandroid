// default package

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class pe5 {
    public final String a;
    public final long b;
    public final byte[] c;
    public final byte[] d;
    public final int e;
    public pe5 f;
    public List g;
    public TL_wallet.WalletOnchainGiftAction h;
    public TL_stars.StarGift i;
    public boolean j;
    public pgc k;
    public long l;
    public volatile boolean m;

    public pe5(String str, long j, byte[] bArr, byte[] bArr2, int i) {
        this.a = str;
        this.b = j;
        this.c = bArr;
        this.d = bArr2;
        this.e = i;
    }

    public static pe5 a(toc tocVar) {
        byte[] bArr;
        int[] iArr;
        soc socVar = tocVar.init_state;
        cy6 cy6Var = null;
        if (socVar != null) {
            byte[] bArr2 = socVar.code;
            byte[] bArr3 = socVar.data;
            cy6 b = (bArr2 == null || bArr2.length <= 0) ? null : q9h.b(bArr2);
            if (bArr3 != null && bArr3.length > 0) {
                cy6Var = q9h.b(bArr3);
            }
            ArrayList arrayList = new ArrayList();
            w0e w0eVar = new w0e();
            arrayList.add(w0eVar);
            ArrayList arrayList2 = new ArrayList();
            if (b != null) {
                arrayList2.add(Integer.valueOf(q9h.a(arrayList, b)));
            }
            if (cy6Var != null) {
                arrayList2.add(Integer.valueOf(q9h.a(arrayList, cy6Var)));
            }
            w0eVar.c = new byte[]{(byte) ((((b != null ? 4 : 0) | (cy6Var != null ? 2 : 0)) << 3) | 4)};
            w0eVar.d = new int[arrayList2.size()];
            int i = 0;
            while (true) {
                iArr = w0eVar.d;
                if (i >= iArr.length) {
                    break;
                }
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            }
            w0eVar.a = iArr.length;
            w0eVar.b = 1;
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
                w0e w0eVar2 = (w0e) obj;
                i3 += (w0eVar2.d.length * i2) + w0eVar2.c.length + 2;
            }
            int i5 = 1;
            while (i5 < 4 && (i3 >>> (i5 << 3)) != 0) {
                i5++;
            }
            int max = Math.max(1, i5);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            q9h.d(byteArrayOutputStream, -1242653582, 4);
            byteArrayOutputStream.write(i2 | 64);
            byteArrayOutputStream.write(max);
            q9h.d(byteArrayOutputStream, arrayList.size(), i2);
            q9h.d(byteArrayOutputStream, 1, i2);
            q9h.d(byteArrayOutputStream, 0, i2);
            q9h.d(byteArrayOutputStream, i3, max);
            q9h.d(byteArrayOutputStream, 0, i2);
            int size3 = arrayList.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj2 = arrayList.get(i6);
                i6++;
                w0e w0eVar3 = (w0e) obj2;
                byteArrayOutputStream.write(w0eVar3.a);
                byteArrayOutputStream.write(w0eVar3.b);
                byte[] bArr4 = w0eVar3.c;
                byteArrayOutputStream.write(bArr4, 0, bArr4.length);
                for (int i7 : w0eVar3.d) {
                    q9h.d(byteArrayOutputStream, i7, i2);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (q9h.a == null) {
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
                q9h.a = iArr2;
            }
            int i12 = -1;
            for (byte b2 : byteArray) {
                i12 = (i12 >>> 8) ^ q9h.a[(b2 ^ i12) & e38.d4];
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
        return new pe5(tocVar.destination, tocVar.value, tocVar.body, bArr, tocVar.mode);
    }

    public static pe5 b(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty() || arrayList.size() > 255) {
            po6.j("Invalid prepared message count");
            return null;
        }
        if (arrayList.size() == 1) {
            return a((toc) arrayList.get(0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pe5 a = a((toc) obj);
            arrayList2.add(a);
            j += a.b;
        }
        pe5 pe5Var = (pe5) arrayList2.get(0);
        pe5 pe5Var2 = new pe5(pe5Var.a, j, pe5Var.c, pe5Var.d, pe5Var.e);
        pe5Var2.g = DesugarCollections.unmodifiableList(arrayList2);
        return pe5Var2;
    }
}
