// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pb9 {
    public static final pb9 a;
    public static final pb9 b;
    public static final /* synthetic */ pb9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    pb9 EF0;

    static {
        pb9 pb9Var = new pb9("FULL_BACKGROUND", 0);
        pb9 pb9Var2 = new pb9("SECTION_COLOR_BACKGROUND", 1);
        pb9 pb9Var3 = new pb9("OPTIMIZED_BACKGROUND", 2);
        a = pb9Var3;
        pb9 pb9Var4 = new pb9("DRAW_VERTICES", 3);
        b = pb9Var4;
        c = new pb9[]{pb9Var, pb9Var2, pb9Var3, pb9Var4};
    }

    public static pb9 valueOf(String str) {
        return (pb9) Enum.valueOf(pb9.class, str);
    }

    public static pb9[] values() {
        return (pb9[]) c.clone();
    }
}
