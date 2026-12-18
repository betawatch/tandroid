// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class u2f extends nue implements Cloneable {
    public boolean H;
    public long a;
    public long b;
    public int c;
    public z2f[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // nue
    public final void a(hue hueVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            hueVar.g(1, 0);
            hueVar.j(j);
        }
        z2f[] z2fVarArr = this.d;
        if (z2fVarArr != null && z2fVarArr.length > 0) {
            int i = 0;
            while (true) {
                z2f[] z2fVarArr2 = this.d;
                if (i >= z2fVarArr2.length) {
                    break;
                }
                z2f z2fVar = z2fVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = bae.b;
        if (!Arrays.equals(bArr, bArr2)) {
            hueVar.c(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            hueVar.c(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            hueVar.b(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            hueVar.g(11, 0);
            if (i2 >= 0) {
                hueVar.e(i2);
            } else {
                hueVar.j(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            hueVar.b(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            hueVar.b(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            hueVar.g(15, 0);
            hueVar.j((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            hueVar.g(17, 0);
            hueVar.j(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            hueVar.c(18, this.w);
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
                hueVar.g(20, 0);
                if (i4 >= 0) {
                    hueVar.e(i4);
                } else {
                    hueVar.j(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            hueVar.b(24, str);
        }
        boolean z = this.H;
        if (z) {
            hueVar.g(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) hueVar.a;
            if (!byteBuffer.hasRemaining()) {
                throw new lo2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            u2f u2fVar = (u2f) d();
            z2f[] z2fVarArr = this.d;
            if (z2fVarArr != null && z2fVarArr.length > 0) {
                u2fVar.d = new z2f[z2fVarArr.length];
                int i = 0;
                while (true) {
                    z2f[] z2fVarArr2 = this.d;
                    if (i >= z2fVarArr2.length) {
                        break;
                    }
                    z2f z2fVar = z2fVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                u2fVar.y = (int[]) iArr.clone();
            }
            return u2fVar;
        } catch (CloneNotSupportedException e) {
            tr7.i(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u2f)) {
            return false;
        }
        u2f u2fVar = (u2f) obj;
        if (this.a != u2fVar.a || this.b != u2fVar.b || this.c != u2fVar.c) {
            return false;
        }
        z2f[] z2fVarArr = this.d;
        z2f[] z2fVarArr2 = u2fVar.d;
        Object obj2 = lve.a;
        int length = z2fVarArr == null ? 0 : z2fVarArr.length;
        int length2 = z2fVarArr2 == null ? 0 : z2fVarArr2.length;
        int i = 0;
        while (i < length) {
            z2f z2fVar = z2fVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            z2f z2fVar2 = z2fVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            z2f z2fVar3 = z2fVarArr[i];
            z2f z2fVar4 = z2fVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, u2fVar.e) || !Arrays.equals(this.f, u2fVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = u2fVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = u2fVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = u2fVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != u2fVar.s || !Arrays.equals(this.w, u2fVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = u2fVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = u2fVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.H == u2fVar.H;
    }

    public final int hashCode() {
        int hashCode = (u2f.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        z2f[] z2fVarArr = this.d;
        Object obj = lve.a;
        int i3 = 0;
        int length = z2fVarArr == null ? 0 : z2fVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            z2f z2fVar = z2fVarArr[i4];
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
