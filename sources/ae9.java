// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ae9 {
    public static final ae9 a;
    public static final ae9 b;
    public static final /* synthetic */ ae9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    ae9 EF0;

    static {
        ae9 ae9Var = new ae9("FULL_BACKGROUND", 0);
        ae9 ae9Var2 = new ae9("SECTION_COLOR_BACKGROUND", 1);
        ae9 ae9Var3 = new ae9("OPTIMIZED_BACKGROUND", 2);
        a = ae9Var3;
        ae9 ae9Var4 = new ae9("DRAW_VERTICES", 3);
        b = ae9Var4;
        c = new ae9[]{ae9Var, ae9Var2, ae9Var3, ae9Var4};
    }

    public static ae9 valueOf(String str) {
        return (ae9) Enum.valueOf(ae9.class, str);
    }

    public static ae9[] values() {
        return (ae9[]) c.clone();
    }
}
