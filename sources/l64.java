// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class l64 implements gj7 {
    public static final qq4 g;
    public static final qq4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        pq4 pq4Var = new pq4();
        pq4Var.s = rj7.n("application/id3");
        g = new qq4(pq4Var);
        pq4 pq4Var2 = new pq4();
        pq4Var2.s = rj7.n("application/x-scte35");
        h = new qq4(pq4Var2);
    }

    public l64(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // gj7
    public final qq4 a() {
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

    @Override // gj7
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
        if (obj == null || l64.class != obj.getClass()) {
            return false;
        }
        l64 l64Var = (l64) obj;
        return this.c == l64Var.c && this.d == l64Var.d && Objects.equals(this.a, l64Var.a) && this.b.equals(l64Var.b) && Arrays.equals(this.e, l64Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int k = os2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
        long j = this.c;
        int i2 = (k + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int hashCode = Arrays.hashCode(this.e) + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        this.f = hashCode;
        return hashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
