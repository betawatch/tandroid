// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ao5 {
    public static final ao5 a;
    public static final ao5 b;
    public static final /* synthetic */ ao5[] c;

    static {
        ao5 ao5Var = new ao5("BACK", 0);
        a = ao5Var;
        ao5 ao5Var2 = new ao5("MENU", 1);
        b = ao5Var2;
        c = new ao5[]{ao5Var, ao5Var2};
    }

    public static ao5 valueOf(String str) {
        return (ao5) Enum.valueOf(ao5.class, str);
    }

    public static ao5[] values() {
        return (ao5[]) c.clone();
    }
}
