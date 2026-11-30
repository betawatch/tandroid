// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ts9 {
    public static final ts9 a;
    public static final ts9 b;
    public static final /* synthetic */ ts9[] c;

    static {
        ts9 ts9Var = new ts9("FRONT", 0);
        a = ts9Var;
        ts9 ts9Var2 = new ts9("BACK", 1);
        b = ts9Var2;
        c = new ts9[]{ts9Var, ts9Var2};
    }

    public static ts9 valueOf(String str) {
        return (ts9) Enum.valueOf(ts9.class, str);
    }

    public static ts9[] values() {
        return (ts9[]) c.clone();
    }
}
