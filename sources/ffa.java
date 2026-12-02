// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ffa {
    public static final efa Companion = new efa();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ ffa(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            p2f.a(i, 15, dfa.a.d());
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
        if (!(obj instanceof ffa)) {
            return false;
        }
        ffa ffaVar = (ffa) obj;
        return pv5.a(this.a, ffaVar.a) && pv5.a(this.b, ffaVar.b) && this.c == ffaVar.c && this.d == ffaVar.d;
    }

    public final int hashCode() {
        int j = (wt2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j2 = this.d;
        return j + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public ffa(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
