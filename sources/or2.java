// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class or2 {
    public static final /* synthetic */ long b = qx.a.objectFieldOffset(or2.class.getDeclaredField("_handled$volatile"));
    private volatile /* synthetic */ int _handled$volatile;
    public final Throwable a;

    public or2(Throwable th, boolean z) {
        this.a = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.a + ']';
    }
}
