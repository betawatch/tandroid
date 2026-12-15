// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gja {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final o93 e;
    public final String f;
    public final String g;

    public gja(String str, String str2, int i, long j, o93 o93Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = o93Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gja)) {
            return false;
        }
        gja gjaVar = (gja) obj;
        return ey5.a(this.a, gjaVar.a) && ey5.a(this.b, gjaVar.b) && this.c == gjaVar.c && this.d == gjaVar.d && this.e.equals(gjaVar.e) && this.f.equals(gjaVar.f) && ey5.a(this.g, gjaVar.g);
    }

    public final int hashCode() {
        int h = (zu2.h(this.a.hashCode() * 31, 31, this.b) + this.c) * 31;
        long j = this.d;
        return this.g.hashCode() + zu2.h((this.e.hashCode() + ((h + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}
