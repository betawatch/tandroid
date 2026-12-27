// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uc0 extends cr6 {
    public final long a;
    public final Integer b;
    public final sa0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final xc0 h;
    public final lc0 i;

    public uc0(long j, Integer num, sa0 sa0Var, long j2, byte[] bArr, String str, long j3, xc0 xc0Var, lc0 lc0Var) {
        this.a = j;
        this.b = num;
        this.c = sa0Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = xc0Var;
        this.i = lc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cr6)) {
            return false;
        }
        cr6 cr6Var = (cr6) obj;
        uc0 uc0Var = (uc0) cr6Var;
        if (this.a != uc0Var.a) {
            return false;
        }
        Integer num = uc0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        sa0 sa0Var = uc0Var.c;
        sa0 sa0Var2 = this.c;
        if (sa0Var2 == null) {
            if (sa0Var != null) {
                return false;
            }
        } else if (!sa0Var2.equals(sa0Var)) {
            return false;
        }
        if (this.d != uc0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (cr6Var instanceof uc0 ? (uc0) cr6Var : uc0Var).e)) {
            return false;
        }
        String str = uc0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != uc0Var.g) {
            return false;
        }
        xc0 xc0Var = uc0Var.h;
        xc0 xc0Var2 = this.h;
        if (xc0Var2 == null) {
            if (xc0Var != null) {
                return false;
            }
        } else if (!xc0Var2.equals(xc0Var)) {
            return false;
        }
        lc0 lc0Var = uc0Var.i;
        lc0 lc0Var2 = this.i;
        return lc0Var2 == null ? lc0Var == null : lc0Var2.equals(lc0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        sa0 sa0Var = this.c;
        int hashCode2 = (hashCode ^ (sa0Var == null ? 0 : sa0Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        xc0 xc0Var = this.h;
        int hashCode5 = (i2 ^ (xc0Var == null ? 0 : xc0Var.hashCode())) * 1000003;
        lc0 lc0Var = this.i;
        return hashCode5 ^ (lc0Var != null ? lc0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
