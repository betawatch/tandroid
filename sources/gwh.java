// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class gwh {
    public static final im9 a(Throwable th) {
        th.getClass();
        return new im9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof im9) {
            throw ((im9) obj).a;
        }
    }
}
