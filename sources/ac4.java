// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ac4 implements kt7 {
    public static final cx4 g;
    public static final cx4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("application/id3");
        g = new cx4(bx4Var);
        bx4 bx4Var2 = new bx4();
        bx4Var2.s = vt7.n("application/x-scte35");
        h = new cx4(bx4Var2);
    }

    public ac4(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // kt7
    public final cx4 a() {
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

    @Override // kt7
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
        if (obj == null || ac4.class != obj.getClass()) {
            return false;
        }
        ac4 ac4Var = (ac4) obj;
        return this.c == ac4Var.c && this.d == ac4Var.d && Objects.equals(this.a, ac4Var.a) && this.b.equals(ac4Var.b) && Arrays.equals(this.e, ac4Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int k = sw2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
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

    @Override // kt7
    public final void b(r67 r67Var) {
    }
}
