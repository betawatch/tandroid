// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gsa {
    public static final fsa Companion = new fsa();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ gsa(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            e4h.a(i, 15, esa.a.d());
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
        if (!(obj instanceof gsa)) {
            return false;
        }
        gsa gsaVar = (gsa) obj;
        return i46.a(this.a, gsaVar.a) && i46.a(this.b, gsaVar.b) && this.c == gsaVar.c && this.d == gsaVar.d;
    }

    public final int hashCode() {
        int k = (sw2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public gsa(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
