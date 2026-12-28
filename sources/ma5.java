// default package

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ma5 {
    public final String a;
    public final long b;
    public final byte[] c;
    public final byte[] d;
    public final int e;
    public ma5 f;
    public List g;
    public TL_wallet.WalletOnchainGiftAction h;
    public TL_stars.StarGift i;
    public boolean j;
    public z1d k;
    public long l;
    public volatile boolean m;

    public ma5(String str, long j, byte[] bArr, byte[] bArr2, int i) {
        this.a = str;
        this.b = j;
        this.c = bArr;
        this.d = bArr2;
        this.e = i;
    }

    public static ma5 a(ufd ufdVar) {
        byte[] bArr;
        int[] iArr;
        tfd tfdVar = ufdVar.init_state;
        ne neVar = null;
        if (tfdVar != null) {
            byte[] bArr2 = tfdVar.code;
            byte[] bArr3 = tfdVar.data;
            ne b = (bArr2 == null || bArr2.length <= 0) ? null : n0i.b(bArr2);
            if (bArr3 != null && bArr3.length > 0) {
                neVar = n0i.b(bArr3);
            }
            ArrayList arrayList = new ArrayList();
            xre xreVar = new xre();
            arrayList.add(xreVar);
            ArrayList arrayList2 = new ArrayList();
            if (b != null) {
                arrayList2.add(Integer.valueOf(n0i.a(arrayList, b)));
            }
            if (neVar != null) {
                arrayList2.add(Integer.valueOf(n0i.a(arrayList, neVar)));
            }
            xreVar.c = new byte[]{(byte) ((((b != null ? 4 : 0) | (neVar != null ? 2 : 0)) << 3) | 4)};
            xreVar.d = new int[arrayList2.size()];
            int i = 0;
            while (true) {
                iArr = xreVar.d;
                if (i >= iArr.length) {
                    break;
                }
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            }
            xreVar.a = iArr.length;
            xreVar.b = 1;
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
                xre xreVar2 = (xre) obj;
                i3 += (xreVar2.d.length * i2) + xreVar2.c.length + 2;
            }
            int i5 = 1;
            while (i5 < 4 && (i3 >>> (i5 << 3)) != 0) {
                i5++;
            }
            int max = Math.max(1, i5);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            n0i.d(byteArrayOutputStream, -1242653582, 4);
            byteArrayOutputStream.write(i2 | 64);
            byteArrayOutputStream.write(max);
            n0i.d(byteArrayOutputStream, arrayList.size(), i2);
            n0i.d(byteArrayOutputStream, 1, i2);
            n0i.d(byteArrayOutputStream, 0, i2);
            n0i.d(byteArrayOutputStream, i3, max);
            n0i.d(byteArrayOutputStream, 0, i2);
            int size3 = arrayList.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj2 = arrayList.get(i6);
                i6++;
                xre xreVar3 = (xre) obj2;
                byteArrayOutputStream.write(xreVar3.a);
                byteArrayOutputStream.write(xreVar3.b);
                byte[] bArr4 = xreVar3.c;
                byteArrayOutputStream.write(bArr4, 0, bArr4.length);
                for (int i7 : xreVar3.d) {
                    n0i.d(byteArrayOutputStream, i7, i2);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (n0i.a == null) {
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
                n0i.a = iArr2;
            }
            int i12 = -1;
            for (byte b2 : byteArray) {
                i12 = (i12 >>> 8) ^ n0i.a[(b2 ^ i12) & yv7.d4];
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
        return new ma5(ufdVar.destination, ufdVar.value, ufdVar.body, bArr, ufdVar.mode);
    }

    public static ma5 b(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty() || arrayList.size() > 255) {
            ji6.l("Invalid prepared message count");
            return null;
        }
        if (arrayList.size() == 1) {
            return a((ufd) arrayList.get(0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ma5 a = a((ufd) obj);
            arrayList2.add(a);
            j += a.b;
        }
        ma5 ma5Var = (ma5) arrayList2.get(0);
        ma5 ma5Var2 = new ma5(ma5Var.a, j, ma5Var.c, ma5Var.d, ma5Var.e);
        ma5Var2.g = DesugarCollections.unmodifiableList(arrayList2);
        return ma5Var2;
    }
}
