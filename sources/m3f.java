// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
