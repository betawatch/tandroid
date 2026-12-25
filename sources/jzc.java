// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jzc extends Exception {
    public jzc(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : jz6.m(j, " @"), th);
    }

    public static jzc a(Exception exc, long j) {
        return exc instanceof jzc ? (jzc) exc : new jzc(exc, j);
    }

    public jzc(String str) {
        super(str.concat(" @UNSET"));
    }

    public jzc(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
