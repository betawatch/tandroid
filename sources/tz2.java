// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tz2 {
    public static final tz2 a;
    public static final /* synthetic */ tz2[] b;

    static {
        tz2 tz2Var = new tz2("COROUTINE_SUSPENDED", 0);
        a = tz2Var;
        b = new tz2[]{tz2Var, new tz2("UNDECIDED", 1), new tz2("RESUMED", 2)};
    }

    public static tz2 valueOf(String str) {
        return (tz2) Enum.valueOf(tz2.class, str);
    }

    public static tz2[] values() {
        return (tz2[]) b.clone();
    }
}
