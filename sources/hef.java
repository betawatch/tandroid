// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hef extends Exception {
    public hef(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : zt6.n(j, " @"), th);
    }

    public static hef a(Exception exc, long j) {
        return exc instanceof hef ? (hef) exc : new hef(exc, j);
    }

    public hef(String str) {
        super(str.concat(" @UNSET"));
    }

    public hef(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
