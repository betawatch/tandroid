// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class n66 {
    public static final n66 a;
    public static final n66 b;
    public static final n66 c;
    public static final n66 d;
    public static final n66 e;
    public static final /* synthetic */ n66[] f;

    static {
        n66 n66Var = new n66("DESTROYED", 0);
        a = n66Var;
        n66 n66Var2 = new n66("INITIALIZED", 1);
        b = n66Var2;
        n66 n66Var3 = new n66("CREATED", 2);
        c = n66Var3;
        n66 n66Var4 = new n66("STARTED", 3);
        d = n66Var4;
        n66 n66Var5 = new n66("RESUMED", 4);
        e = n66Var5;
        f = new n66[]{n66Var, n66Var2, n66Var3, n66Var4, n66Var5};
    }

    public static n66 valueOf(String str) {
        return (n66) Enum.valueOf(n66.class, str);
    }

    public static n66[] values() {
        return (n66[]) f.clone();
    }
}
