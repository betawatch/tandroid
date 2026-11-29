// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class tke extends mce implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public yke[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // mce
    public final void a(obd obdVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            obdVar.r(1, 0);
            obdVar.t(j);
        }
        yke[] ykeVarArr = this.d;
        if (ykeVarArr != null && ykeVarArr.length > 0) {
            int i = 0;
            while (true) {
                yke[] ykeVarArr2 = this.d;
                if (i >= ykeVarArr2.length) {
                    break;
                }
                yke ykeVar = ykeVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = xmd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            obdVar.l(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            obdVar.l(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            obdVar.i(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            obdVar.r(11, 0);
            if (i2 >= 0) {
                obdVar.n(i2);
            } else {
                obdVar.t(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            obdVar.i(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            obdVar.i(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            obdVar.r(15, 0);
            obdVar.t((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            obdVar.r(17, 0);
            obdVar.t(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            obdVar.l(18, this.w);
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
                obdVar.r(20, 0);
                if (i4 >= 0) {
                    obdVar.n(i4);
                } else {
                    obdVar.t(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            obdVar.i(24, str);
        }
        boolean z = this.E;
        if (z) {
            obdVar.r(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) obdVar.b;
            if (!byteBuffer.hasRemaining()) {
                throw new dm2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            tke tkeVar = (tke) d();
            yke[] ykeVarArr = this.d;
            if (ykeVarArr != null && ykeVarArr.length > 0) {
                tkeVar.d = new yke[ykeVarArr.length];
                int i = 0;
                while (true) {
                    yke[] ykeVarArr2 = this.d;
                    if (i >= ykeVarArr2.length) {
                        break;
                    }
                    yke ykeVar = ykeVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                tkeVar.y = (int[]) iArr.clone();
            }
            return tkeVar;
        } catch (CloneNotSupportedException e) {
            c17.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tke)) {
            return false;
        }
        tke tkeVar = (tke) obj;
        if (this.a != tkeVar.a || this.b != tkeVar.b || this.c != tkeVar.c) {
            return false;
        }
        yke[] ykeVarArr = this.d;
        yke[] ykeVarArr2 = tkeVar.d;
        Object obj2 = kde.a;
        int length = ykeVarArr == null ? 0 : ykeVarArr.length;
        int length2 = ykeVarArr2 == null ? 0 : ykeVarArr2.length;
        int i = 0;
        while (i < length) {
            yke ykeVar = ykeVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            yke ykeVar2 = ykeVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            yke ykeVar3 = ykeVarArr[i];
            yke ykeVar4 = ykeVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, tkeVar.e) || !Arrays.equals(this.f, tkeVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = tkeVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = tkeVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = tkeVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != tkeVar.s || !Arrays.equals(this.w, tkeVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = tkeVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = tkeVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.E == tkeVar.E;
    }

    public final int hashCode() {
        int hashCode = (tke.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        yke[] ykeVarArr = this.d;
        Object obj = kde.a;
        int i3 = 0;
        int length = ykeVarArr == null ? 0 : ykeVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            yke ykeVar = ykeVarArr[i4];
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
