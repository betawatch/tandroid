// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ff9 {
    public static final ff9 a;
    public static final ff9 b;
    public static final /* synthetic */ ff9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    ff9 EF0;

    static {
        ff9 ff9Var = new ff9("FULL_BACKGROUND", 0);
        ff9 ff9Var2 = new ff9("SECTION_COLOR_BACKGROUND", 1);
        ff9 ff9Var3 = new ff9("OPTIMIZED_BACKGROUND", 2);
        a = ff9Var3;
        ff9 ff9Var4 = new ff9("DRAW_VERTICES", 3);
        b = ff9Var4;
        c = new ff9[]{ff9Var, ff9Var2, ff9Var3, ff9Var4};
    }

    public static ff9 valueOf(String str) {
        return (ff9) Enum.valueOf(ff9.class, str);
    }

    public static ff9[] values() {
        return (ff9[]) c.clone();
    }
}
