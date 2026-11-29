// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lca {
    public static final kca Companion = new kca();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ lca(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            fze.a(i, 15, jca.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lca)) {
            return false;
        }
        lca lcaVar = (lca) obj;
        return pt5.a(this.a, lcaVar.a) && pt5.a(this.b, lcaVar.b) && this.c == lcaVar.c && this.d == lcaVar.d;
    }

    public final int hashCode() {
        int j = (ht2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j2 = this.d;
        return j + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public lca(long j, String str, String str2, int i) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
