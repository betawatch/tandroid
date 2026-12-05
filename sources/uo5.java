// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uo5 {
    public static final uo5 a;
    public static final uo5 b;
    public static final /* synthetic */ uo5[] c;

    static {
        uo5 uo5Var = new uo5("BACK", 0);
        a = uo5Var;
        uo5 uo5Var2 = new uo5("MENU", 1);
        b = uo5Var2;
        c = new uo5[]{uo5Var, uo5Var2};
    }

    public static uo5 valueOf(String str) {
        return (uo5) Enum.valueOf(uo5.class, str);
    }

    public static uo5[] values() {
        return (uo5[]) c.clone();
    }
}
