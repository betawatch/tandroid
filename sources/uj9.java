// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uj9 {
    public static final uj9 a;
    public static final uj9 b;
    public static final uj9 c;
    public static final /* synthetic */ uj9[] d;

    static {
        uj9 uj9Var = new uj9("BY_PRICE", 0);
        a = uj9Var;
        uj9 uj9Var2 = new uj9("BY_DATE", 1);
        b = uj9Var2;
        uj9 uj9Var3 = new uj9("BY_NUMBER", 2);
        c = uj9Var3;
        d = new uj9[]{uj9Var, uj9Var2, uj9Var3};
    }

    public static uj9 valueOf(String str) {
        return (uj9) Enum.valueOf(uj9.class, str);
    }

    public static uj9[] values() {
        return (uj9[]) d.clone();
    }
}
