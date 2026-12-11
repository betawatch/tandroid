// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kb0 extends wj6 {
    public final long a;
    public final Integer b;
    public final i90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final nb0 h;
    public final bb0 i;

    public kb0(long j, Integer num, i90 i90Var, long j2, byte[] bArr, String str, long j3, nb0 nb0Var, bb0 bb0Var) {
        this.a = j;
        this.b = num;
        this.c = i90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = nb0Var;
        this.i = bb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wj6)) {
            return false;
        }
        wj6 wj6Var = (wj6) obj;
        kb0 kb0Var = (kb0) wj6Var;
        if (this.a != kb0Var.a) {
            return false;
        }
        Integer num = kb0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        i90 i90Var = kb0Var.c;
        i90 i90Var2 = this.c;
        if (i90Var2 == null) {
            if (i90Var != null) {
                return false;
            }
        } else if (!i90Var2.equals(i90Var)) {
            return false;
        }
        if (this.d != kb0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (wj6Var instanceof kb0 ? (kb0) wj6Var : kb0Var).e)) {
            return false;
        }
        String str = kb0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != kb0Var.g) {
            return false;
        }
        nb0 nb0Var = kb0Var.h;
        nb0 nb0Var2 = this.h;
        if (nb0Var2 == null) {
            if (nb0Var != null) {
                return false;
            }
        } else if (!nb0Var2.equals(nb0Var)) {
            return false;
        }
        bb0 bb0Var = kb0Var.i;
        bb0 bb0Var2 = this.i;
        return bb0Var2 == null ? bb0Var == null : bb0Var2.equals(bb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        i90 i90Var = this.c;
        int hashCode2 = (hashCode ^ (i90Var == null ? 0 : i90Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        nb0 nb0Var = this.h;
        int hashCode5 = (i2 ^ (nb0Var == null ? 0 : nb0Var.hashCode())) * 1000003;
        bb0 bb0Var = this.i;
        return hashCode5 ^ (bb0Var != null ? bb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
