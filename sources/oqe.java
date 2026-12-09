// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class oqe extends hie implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public tqe[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // hie
    public final void a(sm9 sm9Var) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            sm9Var.k0(1, 0);
            sm9Var.n0(j);
        }
        tqe[] tqeVarArr = this.d;
        if (tqeVarArr != null && tqeVarArr.length > 0) {
            int i = 0;
            while (true) {
                tqe[] tqeVarArr2 = this.d;
                if (i >= tqeVarArr2.length) {
                    break;
                }
                tqe tqeVar = tqeVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = kvd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            sm9Var.e0(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            sm9Var.e0(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            sm9Var.d0(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            sm9Var.k0(11, 0);
            if (i2 >= 0) {
                sm9Var.h0(i2);
            } else {
                sm9Var.n0(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            sm9Var.d0(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            sm9Var.d0(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            sm9Var.k0(15, 0);
            sm9Var.n0((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            sm9Var.k0(17, 0);
            sm9Var.n0(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            sm9Var.e0(18, this.w);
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
                sm9Var.k0(20, 0);
                if (i4 >= 0) {
                    sm9Var.h0(i4);
                } else {
                    sm9Var.n0(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            sm9Var.d0(24, str);
        }
        boolean z = this.E;
        if (z) {
            sm9Var.k0(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) sm9Var.b;
            if (!byteBuffer.hasRemaining()) {
                throw new wm2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            oqe oqeVar = (oqe) d();
            tqe[] tqeVarArr = this.d;
            if (tqeVarArr != null && tqeVarArr.length > 0) {
                oqeVar.d = new tqe[tqeVarArr.length];
                int i = 0;
                while (true) {
                    tqe[] tqeVarArr2 = this.d;
                    if (i >= tqeVarArr2.length) {
                        break;
                    }
                    tqe tqeVar = tqeVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                oqeVar.y = (int[]) iArr.clone();
            }
            return oqeVar;
        } catch (CloneNotSupportedException e) {
            w47.b(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oqe)) {
            return false;
        }
        oqe oqeVar = (oqe) obj;
        if (this.a != oqeVar.a || this.b != oqeVar.b || this.c != oqeVar.c) {
            return false;
        }
        tqe[] tqeVarArr = this.d;
        tqe[] tqeVarArr2 = oqeVar.d;
        Object obj2 = fje.a;
        int length = tqeVarArr == null ? 0 : tqeVarArr.length;
        int length2 = tqeVarArr2 == null ? 0 : tqeVarArr2.length;
        int i = 0;
        while (i < length) {
            tqe tqeVar = tqeVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            tqe tqeVar2 = tqeVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            tqe tqeVar3 = tqeVarArr[i];
            tqe tqeVar4 = tqeVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, oqeVar.e) || !Arrays.equals(this.f, oqeVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = oqeVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = oqeVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = oqeVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != oqeVar.s || !Arrays.equals(this.w, oqeVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = oqeVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = oqeVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.E == oqeVar.E;
    }

    public final int hashCode() {
        int hashCode = (oqe.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        tqe[] tqeVarArr = this.d;
        Object obj = fje.a;
        int i3 = 0;
        int length = tqeVarArr == null ? 0 : tqeVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            tqe tqeVar = tqeVarArr[i4];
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
