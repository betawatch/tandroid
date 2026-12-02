// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
