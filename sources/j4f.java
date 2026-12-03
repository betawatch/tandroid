// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class j4f {
    public static final rj9 a(Throwable th) {
        th.getClass();
        return new rj9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof rj9) {
            throw ((rj9) obj).a;
        }
    }
}
