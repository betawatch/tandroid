// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class oih extends jah implements Cloneable {
    public boolean H;
    public long a;
    public long b;
    public int c;
    public tih[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // jah
    public final void a(pb6 pb6Var) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            pb6Var.g(1, 0);
            pb6Var.i(j);
        }
        tih[] tihVarArr = this.d;
        if (tihVarArr != null && tihVarArr.length > 0) {
            int i = 0;
            while (true) {
                tih[] tihVarArr2 = this.d;
                if (i >= tihVarArr2.length) {
                    break;
                }
                tih tihVar = tihVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = fqg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            pb6Var.c(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            pb6Var.c(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            pb6Var.b(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            pb6Var.g(11, 0);
            if (i2 >= 0) {
                pb6Var.e(i2);
            } else {
                pb6Var.i(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            pb6Var.b(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            pb6Var.b(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            pb6Var.g(15, 0);
            pb6Var.i((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            pb6Var.g(17, 0);
            pb6Var.i(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            pb6Var.c(18, this.w);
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
                pb6Var.g(20, 0);
                if (i4 >= 0) {
                    pb6Var.e(i4);
                } else {
                    pb6Var.i(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            pb6Var.b(24, str);
        }
        boolean z = this.H;
        if (z) {
            pb6Var.g(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = pb6Var.a;
            if (!byteBuffer.hasRemaining()) {
                throw new rm2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            oih oihVar = (oih) d();
            tih[] tihVarArr = this.d;
            if (tihVarArr != null && tihVarArr.length > 0) {
                oihVar.d = new tih[tihVarArr.length];
                int i = 0;
                while (true) {
                    tih[] tihVarArr2 = this.d;
                    if (i >= tihVarArr2.length) {
                        break;
                    }
                    tih tihVar = tihVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                oihVar.y = (int[]) iArr.clone();
            }
            return oihVar;
        } catch (CloneNotSupportedException e) {
            dn7.j(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oih)) {
            return false;
        }
        oih oihVar = (oih) obj;
        if (this.a != oihVar.a || this.b != oihVar.b || this.c != oihVar.c) {
            return false;
        }
        tih[] tihVarArr = this.d;
        tih[] tihVarArr2 = oihVar.d;
        Object obj2 = hbh.a;
        int length = tihVarArr == null ? 0 : tihVarArr.length;
        int length2 = tihVarArr2 == null ? 0 : tihVarArr2.length;
        int i = 0;
        while (i < length) {
            tih tihVar = tihVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            tih tihVar2 = tihVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            tih tihVar3 = tihVarArr[i];
            tih tihVar4 = tihVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, oihVar.e) || !Arrays.equals(this.f, oihVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = oihVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = oihVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = oihVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != oihVar.s || !Arrays.equals(this.w, oihVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = oihVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = oihVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.H == oihVar.H;
    }

    public final int hashCode() {
        int hashCode = (oih.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        tih[] tihVarArr = this.d;
        Object obj = hbh.a;
        int i3 = 0;
        int length = tihVarArr == null ? 0 : tihVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            tih tihVar = tihVarArr[i4];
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
