// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mc9 {
    public static final mc9 a;
    public static final /* synthetic */ mc9[] b;

    static {
        mc9 mc9Var = new mc9("DEFAULT", 0);
        a = mc9Var;
        b = new mc9[]{mc9Var, new mc9("SIGNED", 1), new mc9("FIXED", 2)};
    }

    public static mc9 valueOf(String str) {
        return (mc9) Enum.valueOf(mc9.class, str);
    }

    public static mc9[] values() {
        return (mc9[]) b.clone();
    }
}
