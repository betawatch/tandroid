// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mga {
    public static final lga Companion = new lga();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ mga(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            l4f.a(i, 15, kga.a.d());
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
        if (!(obj instanceof mga)) {
            return false;
        }
        mga mgaVar = (mga) obj;
        return yv5.a(this.a, mgaVar.a) && yv5.a(this.b, mgaVar.b) && this.c == mgaVar.c && this.d == mgaVar.d;
    }

    public final int hashCode() {
        int j = (zt2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j2 = this.d;
        return j + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public mga(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
