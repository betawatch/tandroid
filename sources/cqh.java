// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class cqh extends xhh implements Cloneable {
    public boolean H;
    public long a;
    public long b;
    public int c;
    public hqh[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // xhh
    public final void a(y6g y6gVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            y6gVar.i(1, 0);
            y6gVar.k(j);
        }
        hqh[] hqhVarArr = this.d;
        if (hqhVarArr != null && hqhVarArr.length > 0) {
            int i = 0;
            while (true) {
                hqh[] hqhVarArr2 = this.d;
                if (i >= hqhVarArr2.length) {
                    break;
                }
                hqh hqhVar = hqhVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = zxg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            y6gVar.d(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            y6gVar.d(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            y6gVar.c(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            y6gVar.i(11, 0);
            if (i2 >= 0) {
                y6gVar.f(i2);
            } else {
                y6gVar.k(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            y6gVar.c(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            y6gVar.c(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            y6gVar.i(15, 0);
            y6gVar.k((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            y6gVar.i(17, 0);
            y6gVar.k(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            y6gVar.d(18, this.w);
        }
        int[] iArr = this.y;
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.y;
                if (i3 >= iArr2.length) {
                    break;
                }
                int i4 = iArr2[i3];
                y6gVar.i(20, 0);
                if (i4 >= 0) {
                    y6gVar.f(i4);
                } else {
                    y6gVar.k(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            y6gVar.c(24, str);
        }
        boolean z = this.H;
        if (z) {
            y6gVar.i(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) y6gVar.b;
            if (!byteBuffer.hasRemaining()) {
                throw new el2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            cqh cqhVar = (cqh) d();
            hqh[] hqhVarArr = this.d;
            if (hqhVarArr != null && hqhVarArr.length > 0) {
                cqhVar.d = new hqh[hqhVarArr.length];
                int i = 0;
                while (true) {
                    hqh[] hqhVarArr2 = this.d;
                    if (i >= hqhVarArr2.length) {
                        break;
                    }
                    hqh hqhVar = hqhVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                cqhVar.y = (int[]) iArr.clone();
            }
            return cqhVar;
        } catch (CloneNotSupportedException e) {
            xi7.j(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cqh)) {
            return false;
        }
        cqh cqhVar = (cqh) obj;
        if (this.a != cqhVar.a || this.b != cqhVar.b || this.c != cqhVar.c) {
            return false;
        }
        hqh[] hqhVarArr = this.d;
        hqh[] hqhVarArr2 = cqhVar.d;
        Object obj2 = vih.a;
        int length = hqhVarArr == null ? 0 : hqhVarArr.length;
        int length2 = hqhVarArr2 == null ? 0 : hqhVarArr2.length;
        int i = 0;
        while (i < length) {
            hqh hqhVar = hqhVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            hqh hqhVar2 = hqhVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            hqh hqhVar3 = hqhVarArr[i];
            hqh hqhVar4 = hqhVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, cqhVar.e) || !Arrays.equals(this.f, cqhVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = cqhVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = cqhVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = cqhVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != cqhVar.s || !Arrays.equals(this.w, cqhVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = cqhVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = cqhVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.H == cqhVar.H;
    }

    public final int hashCode() {
        int hashCode = (cqh.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        hqh[] hqhVarArr = this.d;
        Object obj = vih.a;
        int i3 = 0;
        int length = hqhVarArr == null ? 0 : hqhVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            hqh hqhVar = hqhVarArr[i4];
        }
        int hashCode2 = (Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + (i2 * 961)) * 961)) * 31;
        String str = this.h;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.n;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 961;
        String str3 = this.r;
        int hashCode5 = str3 == null ? 0 : str3.hashCode();
        long j3 = this.s;
        int hashCode6 = (Arrays.hashCode(this.w) + ((((hashCode4 + hashCode5) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 961)) * 31;
        String str4 = this.x;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 961;
        int[] iArr = this.y;
        if (iArr != null && iArr.length != 0) {
            i3 = Arrays.hashCode(iArr);
        }
        return (((hashCode7 + i3) * 29791) + (this.H ? 1231 : 1237)) * 31;
    }
}
