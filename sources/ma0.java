// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ma0 extends hh6 {
    public final long a;
    public final Integer b;
    public final k80 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final pa0 h;
    public final da0 i;

    public ma0(long j, Integer num, k80 k80Var, long j2, byte[] bArr, String str, long j3, pa0 pa0Var, da0 da0Var) {
        this.a = j;
        this.b = num;
        this.c = k80Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = pa0Var;
        this.i = da0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hh6)) {
            return false;
        }
        hh6 hh6Var = (hh6) obj;
        ma0 ma0Var = (ma0) hh6Var;
        if (this.a != ma0Var.a) {
            return false;
        }
        Integer num = ma0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        k80 k80Var = ma0Var.c;
        k80 k80Var2 = this.c;
        if (k80Var2 == null) {
            if (k80Var != null) {
                return false;
            }
        } else if (!k80Var2.equals(k80Var)) {
            return false;
        }
        if (this.d != ma0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (hh6Var instanceof ma0 ? (ma0) hh6Var : ma0Var).e)) {
            return false;
        }
        String str = ma0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != ma0Var.g) {
            return false;
        }
        pa0 pa0Var = ma0Var.h;
        pa0 pa0Var2 = this.h;
        if (pa0Var2 == null) {
            if (pa0Var != null) {
                return false;
            }
        } else if (!pa0Var2.equals(pa0Var)) {
            return false;
        }
        da0 da0Var = ma0Var.i;
        da0 da0Var2 = this.i;
        return da0Var2 == null ? da0Var == null : da0Var2.equals(da0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        k80 k80Var = this.c;
        int hashCode2 = (hashCode ^ (k80Var == null ? 0 : k80Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        pa0 pa0Var = this.h;
        int hashCode5 = (i2 ^ (pa0Var == null ? 0 : pa0Var.hashCode())) * 1000003;
        da0 da0Var = this.i;
        return hashCode5 ^ (da0Var != null ? da0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
