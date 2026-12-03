// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class k4f {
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
