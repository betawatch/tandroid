// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class rv9 {
    public static final rv9 a;
    public static final rv9 b;
    public static final /* synthetic */ rv9[] c;

    static {
        rv9 rv9Var = new rv9("FRONT", 0);
        a = rv9Var;
        rv9 rv9Var2 = new rv9("BACK", 1);
        b = rv9Var2;
        c = new rv9[]{rv9Var, rv9Var2};
    }

    public static rv9 valueOf(String str) {
        return (rv9) Enum.valueOf(rv9.class, str);
    }

    public static rv9[] values() {
        return (rv9[]) c.clone();
    }
}
