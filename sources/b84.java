// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class b84 implements nn7 {
    public static final is4 g;
    public static final is4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        hs4 hs4Var = new hs4();
        hs4Var.s = yn7.n("application/id3");
        g = new is4(hs4Var);
        hs4 hs4Var2 = new hs4();
        hs4Var2.s = yn7.n("application/x-scte35");
        h = new is4(hs4Var2);
    }

    public b84(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // nn7
    public final is4 a() {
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

    @Override // nn7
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
        if (obj == null || b84.class != obj.getClass()) {
            return false;
        }
        b84 b84Var = (b84) obj;
        return this.c == b84Var.c && this.d == b84Var.d && Objects.equals(this.a, b84Var.a) && this.b.equals(b84Var.b) && Arrays.equals(this.e, b84Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int h2 = xu2.h((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
        long j = this.c;
        int i2 = (h2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int hashCode = Arrays.hashCode(this.e) + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        this.f = hashCode;
        return hashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}
