// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class e9f {
    public static final dn9 a(Throwable th) {
        th.getClass();
        return new dn9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof dn9) {
            throw ((dn9) obj).a;
        }
    }
}
