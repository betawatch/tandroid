// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cq8 {
    public static final cq8 a;
    public static final cq8 b;
    public static final cq8 c;
    public static final /* synthetic */ cq8[] d;

    static {
        cq8 cq8Var = new cq8("DEFAULT", 0);
        a = cq8Var;
        cq8 cq8Var2 = new cq8("VERY_LOW", 1);
        b = cq8Var2;
        cq8 cq8Var3 = new cq8("HIGHEST", 2);
        c = cq8Var3;
        d = new cq8[]{cq8Var, cq8Var2, cq8Var3};
    }

    public static cq8 valueOf(String str) {
        return (cq8) Enum.valueOf(cq8.class, str);
    }

    public static cq8[] values() {
        return (cq8[]) d.clone();
    }
}
