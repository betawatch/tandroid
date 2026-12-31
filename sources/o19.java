// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o19 {
    public static final o19 a;
    public static final /* synthetic */ o19[] b;

    static {
        o19 o19Var = new o19("DEFAULT", 0);
        a = o19Var;
        b = new o19[]{o19Var, new o19("SIGNED", 1), new o19("FIXED", 2)};
    }

    public static o19 valueOf(String str) {
        return (o19) Enum.valueOf(o19.class, str);
    }

    public static o19[] values() {
        return (o19[]) b.clone();
    }
}
