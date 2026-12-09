// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class aia {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final c93 e;
    public final String f;
    public final String g;

    public aia(String str, String str2, int i, long j, c93 c93Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = c93Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aia)) {
            return false;
        }
        aia aiaVar = (aia) obj;
        return hx5.a(this.a, aiaVar.a) && hx5.a(this.b, aiaVar.b) && this.c == aiaVar.c && this.d == aiaVar.d && this.e.equals(aiaVar.e) && this.f.equals(aiaVar.f) && hx5.a(this.g, aiaVar.g);
    }

    public final int hashCode() {
        int i = (lu2.i(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return this.g.hashCode() + lu2.i((this.e.hashCode() + ((i + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
