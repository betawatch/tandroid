// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class jcf {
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
