// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class blf {
    public static final tu9 a(Throwable th) {
        th.getClass();
        return new tu9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof tu9) {
            throw ((tu9) obj).a;
        }
    }
}
