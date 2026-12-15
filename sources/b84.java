// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class b84 implements fm7 {
    public static final fs4 g;
    public static final fs4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        es4 es4Var = new es4();
        es4Var.s = qm7.n("application/id3");
        g = new fs4(es4Var);
        es4 es4Var2 = new es4();
        es4Var2.s = qm7.n("application/x-scte35");
        h = new fs4(es4Var2);
    }

    public b84(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // fm7
    public final fs4 a() {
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

    @Override // fm7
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
        int h2 = zu2.h((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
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

    @Override // fm7
    public final void b(nz6 nz6Var) {
    }
}
