// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ake extends Exception {
    public ake(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : qz6.m(j, " @"), th);
    }

    public static ake a(Exception exc, long j) {
        return exc instanceof ake ? (ake) exc : new ake(exc, j);
    }

    public ake(String str) {
        super(str.concat(" @UNSET"));
    }

    public ake(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
