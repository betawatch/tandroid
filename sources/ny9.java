// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ny9 {
    public static final ny9 a;
    public static final ny9 b;
    public static final /* synthetic */ ny9[] c;

    static {
        ny9 ny9Var = new ny9("LINE", 0);
        a = ny9Var;
        ny9 ny9Var2 = new ny9("TAB", 1);
        b = ny9Var2;
        c = new ny9[]{ny9Var, ny9Var2};
    }

    public static ny9 valueOf(String str) {
        return (ny9) Enum.valueOf(ny9.class, str);
    }

    public static ny9[] values() {
        return (ny9[]) c.clone();
    }
}
