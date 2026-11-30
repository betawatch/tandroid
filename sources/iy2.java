// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class iy2 {
    public static final iy2 a;
    public static final iy2 b;
    public static final /* synthetic */ iy2[] c;

    static {
        iy2 iy2Var = new iy2("DEFAULT", 0);
        a = iy2Var;
        iy2 iy2Var2 = new iy2("LAZY", 1);
        iy2 iy2Var3 = new iy2("ATOMIC", 2);
        b = iy2Var3;
        c = new iy2[]{iy2Var, iy2Var2, iy2Var3, new iy2("UNDISPATCHED", 3)};
    }

    public static iy2 valueOf(String str) {
        return (iy2) Enum.valueOf(iy2.class, str);
    }

    public static iy2[] values() {
        return (iy2[]) c.clone();
    }
}
