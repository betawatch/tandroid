// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dr5 {
    public static final dr5 a;
    public static final dr5 b;
    public static final /* synthetic */ dr5[] c;

    static {
        dr5 dr5Var = new dr5("BACK", 0);
        a = dr5Var;
        dr5 dr5Var2 = new dr5("MENU", 1);
        b = dr5Var2;
        c = new dr5[]{dr5Var, dr5Var2};
    }

    public static dr5 valueOf(String str) {
        return (dr5) Enum.valueOf(dr5.class, str);
    }

    public static dr5[] values() {
        return (dr5[]) c.clone();
    }
}
