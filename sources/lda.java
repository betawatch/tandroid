// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lda {
    public static final kda Companion = new kda();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ lda(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            n0f.a(i, 15, jda.a.d());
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
        if (!(obj instanceof lda)) {
            return false;
        }
        lda ldaVar = (lda) obj;
        return xt5.a(this.a, ldaVar.a) && xt5.a(this.b, ldaVar.b) && this.c == ldaVar.c && this.d == ldaVar.d;
    }

    public final int hashCode() {
        int j = (ls2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j2 = this.d;
        return j + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public lda(long j, String str, String str2, int i) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
