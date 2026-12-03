// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lv3 {
    public static final lv3 a;
    public static final lv3 b;
    public static final lv3 c;
    public static final /* synthetic */ lv3[] d;

    static {
        lv3 lv3Var = new lv3("NONE", 0);
        a = lv3Var;
        lv3 lv3Var2 = new lv3("VERTICAL", 1);
        b = lv3Var2;
        lv3 lv3Var3 = new lv3("FULL", 2);
        c = lv3Var3;
        d = new lv3[]{lv3Var, lv3Var2, lv3Var3};
    }

    public static lv3 valueOf(String str) {
        return (lv3) Enum.valueOf(lv3.class, str);
    }

    public static lv3[] values() {
        return (lv3[]) d.clone();
    }
}
