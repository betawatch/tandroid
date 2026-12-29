// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ec0 extends sl6 {
    public final long a;
    public final Integer b;
    public final ca0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final hc0 h;
    public final vb0 i;

    public ec0(long j, Integer num, ca0 ca0Var, long j2, byte[] bArr, String str, long j3, hc0 hc0Var, vb0 vb0Var) {
        this.a = j;
        this.b = num;
        this.c = ca0Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = hc0Var;
        this.i = vb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sl6)) {
            return false;
        }
        sl6 sl6Var = (sl6) obj;
        ec0 ec0Var = (ec0) sl6Var;
        if (this.a != ec0Var.a) {
            return false;
        }
        Integer num = ec0Var.b;
        Integer num2 = this.b;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        ca0 ca0Var = ec0Var.c;
        ca0 ca0Var2 = this.c;
        if (ca0Var2 == null) {
            if (ca0Var != null) {
                return false;
            }
        } else if (!ca0Var2.equals(ca0Var)) {
            return false;
        }
        if (this.d != ec0Var.d) {
            return false;
        }
        if (!Arrays.equals(this.e, (sl6Var instanceof ec0 ? (ec0) sl6Var : ec0Var).e)) {
            return false;
        }
        String str = ec0Var.f;
        String str2 = this.f;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.g != ec0Var.g) {
            return false;
        }
        hc0 hc0Var = ec0Var.h;
        hc0 hc0Var2 = this.h;
        if (hc0Var2 == null) {
            if (hc0Var != null) {
                return false;
            }
        } else if (!hc0Var2.equals(hc0Var)) {
            return false;
        }
        vb0 vb0Var = ec0Var.i;
        vb0 vb0Var2 = this.i;
        return vb0Var2 == null ? vb0Var == null : vb0Var2.equals(vb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        ca0 ca0Var = this.c;
        int hashCode2 = (hashCode ^ (ca0Var == null ? 0 : ca0Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        hc0 hc0Var = this.h;
        int hashCode5 = (i2 ^ (hc0Var == null ? 0 : hc0Var.hashCode())) * 1000003;
        vb0 vb0Var = this.i;
        return hashCode5 ^ (vb0Var != null ? vb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
