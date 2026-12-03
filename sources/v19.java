// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class v19 {
    public static final v19 a;
    public static final /* synthetic */ v19[] b;

    static {
        v19 v19Var = new v19("DEFAULT", 0);
        a = v19Var;
        b = new v19[]{v19Var, new v19("SIGNED", 1), new v19("FIXED", 2)};
    }

    public static v19 valueOf(String str) {
        return (v19) Enum.valueOf(v19.class, str);
    }

    public static v19[] values() {
        return (v19[]) b.clone();
    }
}
