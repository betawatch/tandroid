// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class us9 {
    public static final us9 a;
    public static final us9 b;
    public static final us9 c;
    public static final /* synthetic */ us9[] d;

    static {
        us9 us9Var = new us9("HIGH", 0);
        a = us9Var;
        us9 us9Var2 = new us9("MEDIUM", 1);
        b = us9Var2;
        us9 us9Var3 = new us9("LOW", 2);
        c = us9Var3;
        d = new us9[]{us9Var, us9Var2, us9Var3};
    }

    public static us9 valueOf(String str) {
        return (us9) Enum.valueOf(us9.class, str);
    }

    public static us9[] values() {
        return (us9[]) d.clone();
    }
}
