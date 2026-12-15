// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lb0 extends sk6 {
    public final long a;
    public final Integer b;
    public final j90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final ob0 h;
    public final cb0 i;

    public lb0(long j, Integer num, j90 j90Var, long j2, byte[] bArr, String str, long j3, ob0 ob0Var, cb0 cb0Var) {
        this.a = j;
        this.b = num;
        this.c = j90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = ob0Var;
        this.i = cb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sk6)) {
            return false;
        }
        sk6 sk6Var = (sk6) obj;
        lb0 lb0Var = (lb0) sk6Var;
        if (this.a != lb0Var.a) {
            return false;
        }
        Integer num = lb0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        j90 j90Var = lb0Var.c;
        j90 j90Var2 = this.c;
        if (j90Var2 == null) {
            if (j90Var != null) {
                return false;
            }
        } else if (!j90Var2.equals(j90Var)) {
            return false;
        }
        if (this.d != lb0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (sk6Var instanceof lb0 ? (lb0) sk6Var : lb0Var).e)) {
            return false;
        }
        String str = lb0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != lb0Var.g) {
            return false;
        }
        ob0 ob0Var = lb0Var.h;
        ob0 ob0Var2 = this.h;
        if (ob0Var2 == null) {
            if (ob0Var != null) {
                return false;
            }
        } else if (!ob0Var2.equals(ob0Var)) {
            return false;
        }
        cb0 cb0Var = lb0Var.i;
        cb0 cb0Var2 = this.i;
        return cb0Var2 == null ? cb0Var == null : cb0Var2.equals(cb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        j90 j90Var = this.c;
        int hashCode2 = (hashCode ^ (j90Var == null ? 0 : j90Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        ob0 ob0Var = this.h;
        int hashCode5 = (i2 ^ (ob0Var == null ? 0 : ob0Var.hashCode())) * 1000003;
        cb0 cb0Var = this.i;
        return hashCode5 ^ (cb0Var != null ? cb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
