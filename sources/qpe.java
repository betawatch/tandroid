// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class qpe extends jhe implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public vpe[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // jhe
    public final void a(egd egdVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            egdVar.r(1, 0);
            egdVar.t(j);
        }
        vpe[] vpeVarArr = this.d;
        if (vpeVarArr != null && vpeVarArr.length > 0) {
            int i = 0;
            while (true) {
                vpe[] vpeVarArr2 = this.d;
                if (i >= vpeVarArr2.length) {
                    break;
                }
                vpe vpeVar = vpeVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = nud.b;
        if (!Arrays.equals(bArr, bArr2)) {
            egdVar.i(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            egdVar.i(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            egdVar.f(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            egdVar.r(11, 0);
            if (i2 >= 0) {
                egdVar.n(i2);
            } else {
                egdVar.t(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            egdVar.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            egdVar.f(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            egdVar.r(15, 0);
            egdVar.t((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            egdVar.r(17, 0);
            egdVar.t(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            egdVar.i(18, this.w);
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
                egdVar.r(20, 0);
                if (i4 >= 0) {
                    egdVar.n(i4);
                } else {
                    egdVar.t(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            egdVar.f(24, str);
        }
        boolean z = this.E;
        if (z) {
            egdVar.r(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) egdVar.b;
            if (!byteBuffer.hasRemaining()) {
                throw new nm2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            qpe qpeVar = (qpe) d();
            vpe[] vpeVarArr = this.d;
            if (vpeVarArr != null && vpeVarArr.length > 0) {
                qpeVar.d = new vpe[vpeVarArr.length];
                int i = 0;
                while (true) {
                    vpe[] vpeVarArr2 = this.d;
                    if (i >= vpeVarArr2.length) {
                        break;
                    }
                    vpe vpeVar = vpeVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                qpeVar.y = (int[]) iArr.clone();
            }
            return qpeVar;
        } catch (CloneNotSupportedException e) {
            m37.b(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qpe)) {
            return false;
        }
        qpe qpeVar = (qpe) obj;
        if (this.a != qpeVar.a || this.b != qpeVar.b || this.c != qpeVar.c) {
            return false;
        }
        vpe[] vpeVarArr = this.d;
        vpe[] vpeVarArr2 = qpeVar.d;
        Object obj2 = hie.a;
        int length = vpeVarArr == null ? 0 : vpeVarArr.length;
        int length2 = vpeVarArr2 == null ? 0 : vpeVarArr2.length;
        int i = 0;
        while (i < length) {
            vpe vpeVar = vpeVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            vpe vpeVar2 = vpeVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            vpe vpeVar3 = vpeVarArr[i];
            vpe vpeVar4 = vpeVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, qpeVar.e) || !Arrays.equals(this.f, qpeVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = qpeVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = qpeVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = qpeVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != qpeVar.s || !Arrays.equals(this.w, qpeVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = qpeVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = qpeVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.E == qpeVar.E;
    }

    public final int hashCode() {
        int hashCode = (qpe.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        vpe[] vpeVarArr = this.d;
        Object obj = hie.a;
        int i3 = 0;
        int length = vpeVarArr == null ? 0 : vpeVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            vpe vpeVar = vpeVarArr[i4];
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
