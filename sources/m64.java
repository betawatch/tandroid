// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class m64 implements ej7 {
    public static final kq4 g;
    public static final kq4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        jq4 jq4Var = new jq4();
        jq4Var.s = pj7.n("application/id3");
        g = new kq4(jq4Var);
        jq4 jq4Var2 = new jq4();
        jq4Var2.s = pj7.n("application/x-scte35");
        h = new kq4(jq4Var2);
    }

    public m64(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // ej7
    public final kq4 a() {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
    }

    @Override // ej7
    public final byte[] c() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m64.class != obj.getClass()) {
            return false;
        }
        m64 m64Var = (m64) obj;
        return this.c == m64Var.c && this.d == m64Var.d && Objects.equals(this.a, m64Var.a) && this.b.equals(m64Var.b) && Arrays.equals(this.e, m64Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int j = et2.j((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
        long j2 = this.c;
        int i2 = (j + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.d;
        int hashCode = Arrays.hashCode(this.e) + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31);
        this.f = hashCode;
        return hashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // ej7
    public final void b(pw6 pw6Var) {
    }
}
