// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class icf {
    public static final ap9 a(Throwable th) {
        th.getClass();
        return new ap9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof ap9) {
            throw ((ap9) obj).a;
        }
    }
}
