// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rd9 {
    public static final rd9 a;
    public static final rd9 b;
    public static final /* synthetic */ rd9[] c;

    /* JADX INFO: Fake field, exist only in values array */
    rd9 EF0;

    static {
        rd9 rd9Var = new rd9("FULL_BACKGROUND", 0);
        rd9 rd9Var2 = new rd9("SECTION_COLOR_BACKGROUND", 1);
        rd9 rd9Var3 = new rd9("OPTIMIZED_BACKGROUND", 2);
        a = rd9Var3;
        rd9 rd9Var4 = new rd9("DRAW_VERTICES", 3);
        b = rd9Var4;
        c = new rd9[]{rd9Var, rd9Var2, rd9Var3, rd9Var4};
    }

    public static rd9 valueOf(String str) {
        return (rd9) Enum.valueOf(rd9.class, str);
    }

    public static rd9[] values() {
        return (rd9[]) c.clone();
    }
}
