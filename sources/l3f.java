// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class l3f {
    public static final bj9 a(Throwable th) {
        th.getClass();
        return new bj9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof bj9) {
            throw ((bj9) obj).a;
        }
    }
}
