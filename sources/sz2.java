// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sz2 {
    public static final sz2 a;
    public static final /* synthetic */ sz2[] b;

    static {
        sz2 sz2Var = new sz2("COROUTINE_SUSPENDED", 0);
        a = sz2Var;
        b = new sz2[]{sz2Var, new sz2("UNDECIDED", 1), new sz2("RESUMED", 2)};
    }

    public static sz2 valueOf(String str) {
        return (sz2) Enum.valueOf(sz2.class, str);
    }

    public static sz2[] values() {
        return (sz2[]) b.clone();
    }
}
