// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sha {
    public static final rha Companion = new rha();
    public final String a;
    public final String b;
    public final int c;
    public final long d;

    public /* synthetic */ sha(int i, String str, String str2, int i2, long j) {
        if (15 != (i & 15)) {
            k5f.a(i, 15, qha.a.d());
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
        if (!(obj instanceof sha)) {
            return false;
        }
        sha shaVar = (sha) obj;
        return hx5.a(this.a, shaVar.a) && hx5.a(this.b, shaVar.b) && this.c == shaVar.c && this.d == shaVar.d;
    }

    public final int hashCode() {
        int i = (lu2.i(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", sessionStartTimestampUs=" + this.d + ')';
    }

    public sha(String str, String str2, int i, long j) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
    }
}
