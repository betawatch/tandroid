// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cb0 extends ag6 {
    public final long a;
    public final Integer b;
    public final a90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final fb0 h;
    public final ta0 i;

    public cb0(long j, Integer num, a90 a90Var, long j2, byte[] bArr, String str, long j3, fb0 fb0Var, ta0 ta0Var) {
        this.a = j;
        this.b = num;
        this.c = a90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = fb0Var;
        this.i = ta0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ag6)) {
            return false;
        }
        ag6 ag6Var = (ag6) obj;
        cb0 cb0Var = (cb0) ag6Var;
        if (this.a != cb0Var.a) {
            return false;
        }
        Integer num = cb0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        a90 a90Var = cb0Var.c;
        a90 a90Var2 = this.c;
        if (a90Var2 == null) {
            if (a90Var != null) {
                return false;
            }
        } else if (!a90Var2.equals(a90Var)) {
            return false;
        }
        if (this.d != cb0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (ag6Var instanceof cb0 ? (cb0) ag6Var : cb0Var).e)) {
            return false;
        }
        String str = cb0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != cb0Var.g) {
            return false;
        }
        fb0 fb0Var = cb0Var.h;
        fb0 fb0Var2 = this.h;
        if (fb0Var2 == null) {
            if (fb0Var != null) {
                return false;
            }
        } else if (!fb0Var2.equals(fb0Var)) {
            return false;
        }
        ta0 ta0Var = cb0Var.i;
        ta0 ta0Var2 = this.i;
        return ta0Var2 == null ? ta0Var == null : ta0Var2.equals(ta0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        a90 a90Var = this.c;
        int hashCode2 = (hashCode ^ (a90Var == null ? 0 : a90Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        fb0 fb0Var = this.h;
        int hashCode5 = (i2 ^ (fb0Var == null ? 0 : fb0Var.hashCode())) * 1000003;
        ta0 ta0Var = this.i;
        return hashCode5 ^ (ta0Var != null ? ta0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
