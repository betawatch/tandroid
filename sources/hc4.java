// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hc4 implements ot7 {
    public static final ix4 g;
    public static final ix4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        hx4 hx4Var = new hx4();
        hx4Var.s = zt7.n("application/id3");
        g = new ix4(hx4Var);
        hx4 hx4Var2 = new hx4();
        hx4Var2.s = zt7.n("application/x-scte35");
        h = new ix4(hx4Var2);
    }

    public hc4(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // ot7
    public final ix4 a() {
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

    @Override // ot7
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
        if (obj == null || hc4.class != obj.getClass()) {
            return false;
        }
        hc4 hc4Var = (hc4) obj;
        return this.c == hc4Var.c && this.d == hc4Var.d && Objects.equals(this.a, hc4Var.a) && this.b.equals(hc4Var.b) && Arrays.equals(this.e, hc4Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int k = ax2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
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

    @Override // ot7
    public final void b(y67 y67Var) {
    }
}
