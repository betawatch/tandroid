// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class efa {
    public static final dfa Companion = new dfa();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ efa(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            o2f.a(i, 15, cfa.a.d());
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
        if (!(obj instanceof efa)) {
            return false;
        }
        efa efaVar = (efa) obj;
        return ov5.a(this.a, efaVar.a) && ov5.a(this.b, efaVar.b) && this.c == efaVar.c && this.d == efaVar.d;
    }

    public final int hashCode() {
        int j = (wt2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j2 = this.d;
        return j + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public efa(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
