// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cg9 {
    public static final cg9 a;
    public static final cg9 b;
    public static final /* synthetic */ cg9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    cg9 EF0;

    static {
        cg9 cg9Var = new cg9("FULL_BACKGROUND", 0);
        cg9 cg9Var2 = new cg9("SECTION_COLOR_BACKGROUND", 1);
        cg9 cg9Var3 = new cg9("OPTIMIZED_BACKGROUND", 2);
        a = cg9Var3;
        cg9 cg9Var4 = new cg9("DRAW_VERTICES", 3);
        b = cg9Var4;
        c = new cg9[]{cg9Var, cg9Var2, cg9Var3, cg9Var4};
    }

    public static cg9 valueOf(String str) {
        return (cg9) Enum.valueOf(cg9.class, str);
    }

    public static cg9[] values() {
        return (cg9[]) c.clone();
    }
}
