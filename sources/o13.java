// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o13 {
    public static final o13 a;
    public static final o13 b;
    public static final o13 c;
    public static final o13 d;
    public static final o13 e;
    public static final /* synthetic */ o13[] f;

    static {
        o13 o13Var = new o13("CPU_ACQUIRED", 0);
        a = o13Var;
        o13 o13Var2 = new o13("BLOCKING", 1);
        b = o13Var2;
        o13 o13Var3 = new o13("PARKING", 2);
        c = o13Var3;
        o13 o13Var4 = new o13("DORMANT", 3);
        d = o13Var4;
        o13 o13Var5 = new o13("TERMINATED", 4);
        e = o13Var5;
        f = new o13[]{o13Var, o13Var2, o13Var3, o13Var4, o13Var5};
    }

    public static o13 valueOf(String str) {
        return (o13) Enum.valueOf(o13.class, str);
    }

    public static o13[] values() {
        return (o13[]) f.clone();
    }
}
