// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lw3 {
    public static final lw3 a;
    public static final lw3 b;
    public static final lw3 c;
    public static final /* synthetic */ lw3[] d;

    static {
        lw3 lw3Var = new lw3("NONE", 0);
        a = lw3Var;
        lw3 lw3Var2 = new lw3("VERTICAL", 1);
        b = lw3Var2;
        lw3 lw3Var3 = new lw3("FULL", 2);
        c = lw3Var3;
        d = new lw3[]{lw3Var, lw3Var2, lw3Var3};
    }

    public static lw3 valueOf(String str) {
        return (lw3) Enum.valueOf(lw3.class, str);
    }

    public static lw3[] values() {
        return (lw3[]) d.clone();
    }
}
