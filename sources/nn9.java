// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nn9 {
    public static final nn9 a;
    public static final nn9 b;
    public static final /* synthetic */ nn9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    nn9 EF0;

    static {
        nn9 nn9Var = new nn9("FULL_BACKGROUND", 0);
        nn9 nn9Var2 = new nn9("SECTION_COLOR_BACKGROUND", 1);
        nn9 nn9Var3 = new nn9("OPTIMIZED_BACKGROUND", 2);
        a = nn9Var3;
        nn9 nn9Var4 = new nn9("DRAW_VERTICES", 3);
        b = nn9Var4;
        c = new nn9[]{nn9Var, nn9Var2, nn9Var3, nn9Var4};
    }

    public static nn9 valueOf(String str) {
        return (nn9) Enum.valueOf(nn9.class, str);
    }

    public static nn9[] values() {
        return (nn9[]) c.clone();
    }
}
