// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bg9 {
    public static final bg9 a;
    public static final bg9 b;
    public static final /* synthetic */ bg9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    bg9 EF0;

    static {
        bg9 bg9Var = new bg9("FULL_BACKGROUND", 0);
        bg9 bg9Var2 = new bg9("SECTION_COLOR_BACKGROUND", 1);
        bg9 bg9Var3 = new bg9("OPTIMIZED_BACKGROUND", 2);
        a = bg9Var3;
        bg9 bg9Var4 = new bg9("DRAW_VERTICES", 3);
        b = bg9Var4;
        c = new bg9[]{bg9Var, bg9Var2, bg9Var3, bg9Var4};
    }

    public static bg9 valueOf(String str) {
        return (bg9) Enum.valueOf(bg9.class, str);
    }

    public static bg9[] values() {
        return (bg9[]) c.clone();
    }
}
