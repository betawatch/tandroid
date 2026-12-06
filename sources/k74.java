// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k74 implements pk7 {
    public static final or4 g;
    public static final or4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        nr4 nr4Var = new nr4();
        nr4Var.s = al7.n("application/id3");
        g = new or4(nr4Var);
        nr4 nr4Var2 = new nr4();
        nr4Var2.s = al7.n("application/x-scte35");
        h = new or4(nr4Var2);
    }

    public k74(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // pk7
    public final or4 a() {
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

    @Override // pk7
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
        if (obj == null || k74.class != obj.getClass()) {
            return false;
        }
        k74 k74Var = (k74) obj;
        return this.c == k74Var.c && this.d == k74Var.d && Objects.equals(this.a, k74Var.a) && this.b.equals(k74Var.b) && Arrays.equals(this.e, k74Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int i2 = gu2.i((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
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

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}
