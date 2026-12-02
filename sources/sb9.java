// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class sb9 {
    public static final sb9 a;
    public static final sb9 b;
    public static final /* synthetic */ sb9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    sb9 EF0;

    static {
        sb9 sb9Var = new sb9("FULL_BACKGROUND", 0);
        sb9 sb9Var2 = new sb9("SECTION_COLOR_BACKGROUND", 1);
        sb9 sb9Var3 = new sb9("OPTIMIZED_BACKGROUND", 2);
        a = sb9Var3;
        sb9 sb9Var4 = new sb9("DRAW_VERTICES", 3);
        b = sb9Var4;
        c = new sb9[]{sb9Var, sb9Var2, sb9Var3, sb9Var4};
    }

    public static sb9 valueOf(String str) {
        return (sb9) Enum.valueOf(sb9.class, str);
    }

    public static sb9[] values() {
        return (sb9[]) c.clone();
    }
}
