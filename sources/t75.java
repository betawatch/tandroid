// default package

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class t75 {
    public final String a;
    public final long b;
    public final byte[] c;
    public final byte[] d;
    public final int e;
    public t75 f;
    public List g;
    public pbd h;
    public fwc i;
    public boolean j;
    public zbd k;
    public long l;
    public volatile boolean m;

    public t75(String str, long j, byte[] bArr, byte[] bArr2, int i) {
        this.a = str;
        this.b = j;
        this.c = bArr;
        this.d = bArr2;
        this.e = i;
    }

    public static t75 a(grd grdVar) {
        byte[] bArr;
        int[] iArr;
        frd frdVar = grdVar.init_state;
        so6 so6Var = null;
        if (frdVar != null) {
            byte[] bArr2 = frdVar.code;
            byte[] bArr3 = frdVar.data;
            so6 b = (bArr2 == null || bArr2.length <= 0) ? null : adi.b(bArr2);
            if (bArr3 != null && bArr3.length > 0) {
                so6Var = adi.b(bArr3);
            }
            ArrayList arrayList = new ArrayList();
            u3f u3fVar = new u3f();
            arrayList.add(u3fVar);
            ArrayList arrayList2 = new ArrayList();
            if (b != null) {
                arrayList2.add(Integer.valueOf(adi.a(arrayList, b)));
            }
            if (so6Var != null) {
                arrayList2.add(Integer.valueOf(adi.a(arrayList, so6Var)));
            }
            u3fVar.c = new byte[]{(byte) ((((b != null ? 4 : 0) | (so6Var != null ? 2 : 0)) << 3) | 4)};
            u3fVar.d = new int[arrayList2.size()];
            int i = 0;
            while (true) {
                iArr = u3fVar.d;
                if (i >= iArr.length) {
                    break;
                }
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            }
            u3fVar.a = iArr.length;
            u3fVar.b = 1;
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
                u3f u3fVar2 = (u3f) obj;
                i3 += (u3fVar2.d.length * i2) + u3fVar2.c.length + 2;
            }
            int i5 = 1;
            while (i5 < 4 && (i3 >>> (i5 << 3)) != 0) {
                i5++;
            }
            int max = Math.max(1, i5);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            adi.d(byteArrayOutputStream, -1242653582, 4);
            byteArrayOutputStream.write(i2 | 64);
            byteArrayOutputStream.write(max);
            adi.d(byteArrayOutputStream, arrayList.size(), i2);
            adi.d(byteArrayOutputStream, 1, i2);
            adi.d(byteArrayOutputStream, 0, i2);
            adi.d(byteArrayOutputStream, i3, max);
            adi.d(byteArrayOutputStream, 0, i2);
            int size3 = arrayList.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj2 = arrayList.get(i6);
                i6++;
                u3f u3fVar3 = (u3f) obj2;
                byteArrayOutputStream.write(u3fVar3.a);
                byteArrayOutputStream.write(u3fVar3.b);
                byte[] bArr4 = u3fVar3.c;
                byteArrayOutputStream.write(bArr4, 0, bArr4.length);
                for (int i7 : u3fVar3.d) {
                    adi.d(byteArrayOutputStream, i7, i2);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (adi.a == null) {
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
                adi.a = iArr2;
            }
            int i12 = -1;
            for (byte b2 : byteArray) {
                i12 = (i12 >>> 8) ^ adi.a[(b2 ^ i12) & ws7.d4];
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
        return new t75(grdVar.destination, grdVar.value, grdVar.body, bArr, grdVar.mode);
    }

    public static t75 b(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty() || arrayList.size() > 255) {
            qf6.j("Invalid prepared message count");
            return null;
        }
        if (arrayList.size() == 1) {
            return a((grd) arrayList.get(0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t75 a = a((grd) obj);
            arrayList2.add(a);
            j += a.b;
        }
        t75 t75Var = (t75) arrayList2.get(0);
        t75 t75Var2 = new t75(t75Var.a, j, t75Var.c, t75Var.d, t75Var.e);
        t75Var2.g = DesugarCollections.unmodifiableList(arrayList2);
        return t75Var2;
    }
}
