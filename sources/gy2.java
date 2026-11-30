// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gy2 {
    public static final gy2 a;
    public static final /* synthetic */ gy2[] b;

    static {
        gy2 gy2Var = new gy2("COROUTINE_SUSPENDED", 0);
        a = gy2Var;
        b = new gy2[]{gy2Var, new gy2("UNDECIDED", 1), new gy2("RESUMED", 2)};
    }

    public static gy2 valueOf(String str) {
        return (gy2) Enum.valueOf(gy2.class, str);
    }

    public static gy2[] values() {
        return (gy2[]) b.clone();
    }
}
