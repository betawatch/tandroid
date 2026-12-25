// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fc4 implements at7 {
    public static final gx4 g;
    public static final gx4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        fx4 fx4Var = new fx4();
        fx4Var.s = lt7.n("application/id3");
        g = new gx4(fx4Var);
        fx4 fx4Var2 = new fx4();
        fx4Var2.s = lt7.n("application/x-scte35");
        h = new gx4(fx4Var2);
    }

    public fc4(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // at7
    public final gx4 a() {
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

    @Override // at7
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
        if (obj == null || fc4.class != obj.getClass()) {
            return false;
        }
        fc4 fc4Var = (fc4) obj;
        return this.c == fc4Var.c && this.d == fc4Var.d && Objects.equals(this.a, fc4Var.a) && this.b.equals(fc4Var.b) && Arrays.equals(this.e, fc4Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int k = yw2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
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

    @Override // at7
    public final void b(j67 j67Var) {
    }
}
