// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class jmf {
    public static final tv9 a(Throwable th) {
        th.getClass();
        return new tv9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof tv9) {
            throw ((tv9) obj).a;
        }
    }
}
