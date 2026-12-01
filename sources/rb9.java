// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rb9 {
    public static final rb9 a;
    public static final rb9 b;
    public static final /* synthetic */ rb9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    rb9 EF0;

    static {
        rb9 rb9Var = new rb9("FULL_BACKGROUND", 0);
        rb9 rb9Var2 = new rb9("SECTION_COLOR_BACKGROUND", 1);
        rb9 rb9Var3 = new rb9("OPTIMIZED_BACKGROUND", 2);
        a = rb9Var3;
        rb9 rb9Var4 = new rb9("DRAW_VERTICES", 3);
        b = rb9Var4;
        c = new rb9[]{rb9Var, rb9Var2, rb9Var3, rb9Var4};
    }

    public static rb9 valueOf(String str) {
        return (rb9) Enum.valueOf(rb9.class, str);
    }

    public static rb9[] values() {
        return (rb9[]) c.clone();
    }
}
