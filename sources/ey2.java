// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ey2 {
    public static final ey2 a;
    public static final /* synthetic */ ey2[] b;

    static {
        ey2 ey2Var = new ey2("COROUTINE_SUSPENDED", 0);
        a = ey2Var;
        b = new ey2[]{ey2Var, new ey2("UNDECIDED", 1), new ey2("RESUMED", 2)};
    }

    public static ey2 valueOf(String str) {
        return (ey2) Enum.valueOf(ey2.class, str);
    }

    public static ey2[] values() {
        return (ey2[]) b.clone();
    }
}
