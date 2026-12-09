// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class f7f {
    public static final cm9 a(Throwable th) {
        th.getClass();
        return new cm9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof cm9) {
            throw ((cm9) obj).a;
        }
    }
}
