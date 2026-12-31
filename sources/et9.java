// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class et9 {
    public static final et9 a;
    public static final et9 b;
    public static final /* synthetic */ et9[] c;

    static {
        et9 et9Var = new et9("FRONT", 0);
        a = et9Var;
        et9 et9Var2 = new et9("BACK", 1);
        b = et9Var2;
        c = new et9[]{et9Var, et9Var2};
    }

    public static et9 valueOf(String str) {
        return (et9) Enum.valueOf(et9.class, str);
    }

    public static et9[] values() {
        return (et9[]) c.clone();
    }
}
