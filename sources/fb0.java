// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fb0 extends si6 {
    public final long a;
    public final Integer b;
    public final d90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final ib0 h;
    public final wa0 i;

    public fb0(long j, Integer num, d90 d90Var, long j2, byte[] bArr, String str, long j3, ib0 ib0Var, wa0 wa0Var) {
        this.a = j;
        this.b = num;
        this.c = d90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = ib0Var;
        this.i = wa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof si6)) {
            return false;
        }
        si6 si6Var = (si6) obj;
        fb0 fb0Var = (fb0) si6Var;
        if (this.a != fb0Var.a) {
            return false;
        }
        Integer num = fb0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        d90 d90Var = fb0Var.c;
        d90 d90Var2 = this.c;
        if (d90Var2 == null) {
            if (d90Var != null) {
                return false;
            }
        } else if (!d90Var2.equals(d90Var)) {
            return false;
        }
        if (this.d != fb0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (si6Var instanceof fb0 ? (fb0) si6Var : fb0Var).e)) {
            return false;
        }
        String str = fb0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != fb0Var.g) {
            return false;
        }
        ib0 ib0Var = fb0Var.h;
        ib0 ib0Var2 = this.h;
        if (ib0Var2 == null) {
            if (ib0Var != null) {
                return false;
            }
        } else if (!ib0Var2.equals(ib0Var)) {
            return false;
        }
        wa0 wa0Var = fb0Var.i;
        wa0 wa0Var2 = this.i;
        return wa0Var2 == null ? wa0Var == null : wa0Var2.equals(wa0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        d90 d90Var = this.c;
        int hashCode2 = (hashCode ^ (d90Var == null ? 0 : d90Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        ib0 ib0Var = this.h;
        int hashCode5 = (i2 ^ (ib0Var == null ? 0 : ib0Var.hashCode())) * 1000003;
        wa0 wa0Var = this.i;
        return hashCode5 ^ (wa0Var != null ? wa0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
