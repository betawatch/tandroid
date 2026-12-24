// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class o79 {
    public static final o79 a;
    public static final /* synthetic */ o79[] b;

    static {
        o79 o79Var = new o79("DEFAULT", 0);
        a = o79Var;
        b = new o79[]{o79Var, new o79("SIGNED", 1), new o79("FIXED", 2)};
    }

    public static o79 valueOf(String str) {
        return (o79) Enum.valueOf(o79.class, str);
    }

    public static o79[] values() {
        return (o79[]) b.clone();
    }
}
