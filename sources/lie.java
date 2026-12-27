// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lie extends Exception {
    public lie(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : cz6.m(j, " @"), th);
    }

    public static lie a(Exception exc, long j) {
        return exc instanceof lie ? (lie) exc : new lie(exc, j);
    }

    public lie(String str) {
        super(str.concat(" @UNSET"));
    }

    public lie(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
