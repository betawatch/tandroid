// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jc9 {
    public static final jc9 a;
    public static final jc9 b;
    public static final /* synthetic */ jc9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    jc9 EF0;

    static {
        jc9 jc9Var = new jc9("FULL_BACKGROUND", 0);
        jc9 jc9Var2 = new jc9("SECTION_COLOR_BACKGROUND", 1);
        jc9 jc9Var3 = new jc9("OPTIMIZED_BACKGROUND", 2);
        a = jc9Var3;
        jc9 jc9Var4 = new jc9("DRAW_VERTICES", 3);
        b = jc9Var4;
        c = new jc9[]{jc9Var, jc9Var2, jc9Var3, jc9Var4};
    }

    public static jc9 valueOf(String str) {
        return (jc9) Enum.valueOf(jc9.class, str);
    }

    public static jc9[] values() {
        return (jc9[]) c.clone();
    }
}
