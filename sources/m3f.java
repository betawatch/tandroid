// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class m3f {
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
