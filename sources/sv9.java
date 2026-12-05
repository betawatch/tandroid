// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class sv9 {
    public static final sv9 a;
    public static final sv9 b;
    public static final sv9 c;
    public static final /* synthetic */ sv9[] d;

    static {
        sv9 sv9Var = new sv9("HIGH", 0);
        a = sv9Var;
        sv9 sv9Var2 = new sv9("MEDIUM", 1);
        b = sv9Var2;
        sv9 sv9Var3 = new sv9("LOW", 2);
        c = sv9Var3;
        d = new sv9[]{sv9Var, sv9Var2, sv9Var3};
    }

    public static sv9 valueOf(String str) {
        return (sv9) Enum.valueOf(sv9.class, str);
    }

    public static sv9[] values() {
        return (sv9[]) d.clone();
    }
}
