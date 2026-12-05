// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class eba {
    public static final ct8 b;
    public static final ct8 c;
    public static final ct8 d;
    public static final ct8 e;
    public static final int a = e8f.b(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final int f = e8f.b(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        byte b2 = 19;
        b = new ct8("PERMIT", b2);
        c = new ct8("TAKEN", b2);
        d = new ct8("BROKEN", b2);
        e = new ct8("CANCELLED", b2);
    }
}
