// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pa9 {
    public static final pa9 a;
    public static final pa9 b;
    public static final /* synthetic */ pa9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    pa9 EF0;

    static {
        pa9 pa9Var = new pa9("FULL_BACKGROUND", 0);
        pa9 pa9Var2 = new pa9("SECTION_COLOR_BACKGROUND", 1);
        pa9 pa9Var3 = new pa9("OPTIMIZED_BACKGROUND", 2);
        a = pa9Var3;
        pa9 pa9Var4 = new pa9("DRAW_VERTICES", 3);
        b = pa9Var4;
        c = new pa9[]{pa9Var, pa9Var2, pa9Var3, pa9Var4};
    }

    public static pa9 valueOf(String str) {
        return (pa9) Enum.valueOf(pa9.class, str);
    }

    public static pa9[] values() {
        return (pa9[]) c.clone();
    }
}
