// default package

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class nse extends gke implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public sse[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override // gke
    public final void a(q1e q1eVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            q1eVar.i(1, 0);
            q1eVar.k(j);
        }
        sse[] sseVarArr = this.d;
        if (sseVarArr != null && sseVarArr.length > 0) {
            int i = 0;
            while (true) {
                sse[] sseVarArr2 = this.d;
                if (i >= sseVarArr2.length) {
                    break;
                }
                sse sseVar = sseVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = jxd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            q1eVar.c(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            q1eVar.c(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            q1eVar.b(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            q1eVar.i(11, 0);
            if (i2 >= 0) {
                q1eVar.e(i2);
            } else {
                q1eVar.k(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            q1eVar.b(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            q1eVar.b(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            q1eVar.i(15, 0);
            q1eVar.k((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            q1eVar.i(17, 0);
            q1eVar.k(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            q1eVar.c(18, this.w);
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
                q1eVar.i(20, 0);
                if (i4 >= 0) {
                    q1eVar.e(i4);
                } else {
                    q1eVar.k(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            q1eVar.b(24, str);
        }
        boolean z = this.E;
        if (z) {
            q1eVar.i(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) q1eVar.a;
            if (!byteBuffer.hasRemaining()) {
                throw new in2(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }
    }

    public final Object clone() {
        try {
            nse nseVar = (nse) d();
            sse[] sseVarArr = this.d;
            if (sseVarArr != null && sseVarArr.length > 0) {
                nseVar.d = new sse[sseVarArr.length];
                int i = 0;
                while (true) {
                    sse[] sseVarArr2 = this.d;
                    if (i >= sseVarArr2.length) {
                        break;
                    }
                    sse sseVar = sseVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                nseVar.y = (int[]) iArr.clone();
            }
            return nseVar;
        } catch (CloneNotSupportedException e) {
            l57.a(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nse)) {
            return false;
        }
        nse nseVar = (nse) obj;
        if (this.a != nseVar.a || this.b != nseVar.b || this.c != nseVar.c) {
            return false;
        }
        sse[] sseVarArr = this.d;
        sse[] sseVarArr2 = nseVar.d;
        Object obj2 = ele.a;
        int length = sseVarArr == null ? 0 : sseVarArr.length;
        int length2 = sseVarArr2 == null ? 0 : sseVarArr2.length;
        int i = 0;
        while (i < length) {
            sse sseVar = sseVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            sse sseVar2 = sseVarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            sse sseVar3 = sseVarArr[i];
            sse sseVar4 = sseVarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, nseVar.e) || !Arrays.equals(this.f, nseVar.f)) {
            return false;
        }
        String str = this.h;
        String str2 = nseVar.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.n;
        String str4 = nseVar.n;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.r;
        String str6 = nseVar.r;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.s != nseVar.s || !Arrays.equals(this.w, nseVar.w)) {
            return false;
        }
        String str7 = this.x;
        String str8 = nseVar.x;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.y;
        int[] iArr2 = nseVar.y;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.E == nseVar.E;
    }

    public final int hashCode() {
        int hashCode = (nse.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        sse[] sseVarArr = this.d;
        Object obj = ele.a;
        int i3 = 0;
        int length = sseVarArr == null ? 0 : sseVarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            sse sseVar = sseVarArr[i4];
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
