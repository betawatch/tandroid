// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class c9f {
    public static final bn9 a(Throwable th) {
        th.getClass();
        return new bn9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof bn9) {
            throw ((bn9) obj).a;
        }
    }
}
