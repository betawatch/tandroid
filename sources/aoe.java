// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class aoe extends tfe implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public foe[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // tfe
    public final void a(wed wedVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            wedVar.r(1, 0);
            wedVar.t(j);
        }
        foe[] foeVarArr = this.d;
        if (foeVarArr != null && foeVarArr.length > 0) {
            int i = 0;
            while (true) {
                foe[] foeVarArr2 = this.d;
                if (i >= foeVarArr2.length) {
                    break;
                }
                foe foeVar = foeVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = xsd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            wedVar.l(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            wedVar.l(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            wedVar.i(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            wedVar.r(11, 0);
            if (i2 >= 0) {
                wedVar.p(i2);
            } else {
                wedVar.t(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            wedVar.i(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            wedVar.i(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            wedVar.r(15, 0);
            wedVar.t((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            wedVar.r(17, 0);
            wedVar.t(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            wedVar.l(18, this.w);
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
                wedVar.r(20, 0);
                if (i4 >= 0) {
                    wedVar.p(i4);
                } else {
                    wedVar.t(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            wedVar.i(24, str);
        }
        boolean z = this.E;
        if (z) {
            wedVar.r(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) wedVar.b;
            if (!byteBuffer.hasRemaining()) {
                throw new om2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            aoe aoeVar = (aoe) d();
            foe[] foeVarArr = this.d;
            if (foeVarArr != null && foeVarArr.length > 0) {
                aoeVar.d = new foe[foeVarArr.length];
                int i = 0;
                while (true) {
                    foe[] foeVarArr2 = this.d;
                    if (i >= foeVarArr2.length) {
                        break;
                    }
                    foe foeVar = foeVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                aoeVar.y = (int[]) iArr.clone();
            }
            return aoeVar;
        } catch (CloneNotSupportedException e) {
            c37.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aoe)) {
            return false;
        }
        aoe aoeVar = (aoe) obj;
        if (this.a != aoeVar.a || this.b != aoeVar.b || this.c != aoeVar.c) {
            return false;
        }
        foe[] foeVarArr = this.d;
        foe[] foeVarArr2 = aoeVar.d;
        Object obj2 = rge.a;
        int length = foeVarArr == null ? 0 : foeVarArr.length;
        int length2 = foeVarArr2 == null ? 0 : foeVarArr2.length;
        int i = 0;
        while (i < length) {
            foe foeVar = foeVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            foe foeVar2 = foeVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            foe foeVar3 = foeVarArr[i];
            foe foeVar4 = foeVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, aoeVar.e) || !Arrays.equals(this.f, aoeVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = aoeVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = aoeVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = aoeVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != aoeVar.s || !Arrays.equals(this.w, aoeVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = aoeVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = aoeVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.E == aoeVar.E;
    }

    public final int hashCode() {
        int hashCode = (aoe.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        foe[] foeVarArr = this.d;
        Object obj = rge.a;
        int i3 = 0;
        int length = foeVarArr == null ? 0 : foeVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            foe foeVar = foeVarArr[i4];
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
        return (((hashCode7 + i3) * 29791) + (this.E ? 1231 : 1237)) * 31;
    }
}
