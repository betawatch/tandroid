// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class b09 {
    public static final b09 a;
    public static final /* synthetic */ b09[] b;

    static {
        b09 b09Var = new b09("DEFAULT", 0);
        a = b09Var;
        b = new b09[]{b09Var, new b09("SIGNED", 1), new b09("FIXED", 2)};
    }

    public static b09 valueOf(String str) {
        return (b09) Enum.valueOf(b09.class, str);
    }

    public static b09[] values() {
        return (b09[]) b.clone();
    }
}
