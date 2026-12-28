// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qz2 {
    public static final qz2 a;
    public static final /* synthetic */ qz2[] b;

    static {
        qz2 qz2Var = new qz2("COROUTINE_SUSPENDED", 0);
        a = qz2Var;
        b = new qz2[]{qz2Var, new qz2("UNDECIDED", 1), new qz2("RESUMED", 2)};
    }

    public static qz2 valueOf(String str) {
        return (qz2) Enum.valueOf(qz2.class, str);
    }

    public static qz2[] values() {
        return (qz2[]) b.clone();
    }
}
