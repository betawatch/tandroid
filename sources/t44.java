// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t44 implements rg7 {
    public static final wo4 g;
    public static final wo4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        vo4 vo4Var = new vo4();
        vo4Var.s = ch7.n("application/id3");
        g = new wo4(vo4Var);
        vo4 vo4Var2 = new vo4();
        vo4Var2.s = ch7.n("application/x-scte35");
        h = new wo4(vo4Var2);
    }

    public t44(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // rg7
    public final wo4 a() {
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

    @Override // rg7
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
        if (obj == null || t44.class != obj.getClass()) {
            return false;
        }
        t44 t44Var = (t44) obj;
        return this.c == t44Var.c && this.d == t44Var.d && Objects.equals(this.a, t44Var.a) && this.b.equals(t44Var.b) && Arrays.equals(this.e, t44Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int k = sr2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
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

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
