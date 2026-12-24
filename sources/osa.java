// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class osa {
    public static final nsa Companion = new nsa();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ osa(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            wkf.a(i, 15, msa.a.d());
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
        if (!(obj instanceof osa)) {
            return false;
        }
        osa osaVar = (osa) obj;
        return q46.a(this.a, osaVar.a) && q46.a(this.b, osaVar.b) && this.c == osaVar.c && this.d == osaVar.d;
    }

    public final int hashCode() {
        int k = (ax2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return k + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public osa(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
