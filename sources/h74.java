// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class h74 implements yj7 {
    public static final er4 g;
    public static final er4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        dr4 dr4Var = new dr4();
        dr4Var.s = jk7.n("application/id3");
        g = new er4(dr4Var);
        dr4 dr4Var2 = new dr4();
        dr4Var2.s = jk7.n("application/x-scte35");
        h = new er4(dr4Var2);
    }

    public h74(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // yj7
    public final er4 a() {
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

    @Override // yj7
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
        if (obj == null || h74.class != obj.getClass()) {
            return false;
        }
        h74 h74Var = (h74) obj;
        return this.c == h74Var.c && this.d == h74Var.d && Objects.equals(this.a, h74Var.a) && this.b.equals(h74Var.b) && Arrays.equals(this.e, h74Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int i2 = zt2.i((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
        long j = this.c;
        int i3 = (i2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int hashCode = Arrays.hashCode(this.e) + ((i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        this.f = hashCode;
        return hashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // yj7
    public final void b(jx6 jx6Var) {
    }
}
