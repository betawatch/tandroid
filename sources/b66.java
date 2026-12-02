// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class b66 {
    public static final b66 a;
    public static final b66 b;
    public static final b66 c;
    public static final b66 d;
    public static final b66 e;
    public static final /* synthetic */ b66[] f;

    static {
        b66 b66Var = new b66("DESTROYED", 0);
        a = b66Var;
        b66 b66Var2 = new b66("INITIALIZED", 1);
        b = b66Var2;
        b66 b66Var3 = new b66("CREATED", 2);
        c = b66Var3;
        b66 b66Var4 = new b66("STARTED", 3);
        d = b66Var4;
        b66 b66Var5 = new b66("RESUMED", 4);
        e = b66Var5;
        f = new b66[]{b66Var, b66Var2, b66Var3, b66Var4, b66Var5};
    }

    public static b66 valueOf(String str) {
        return (b66) Enum.valueOf(b66.class, str);
    }

    public static b66[] values() {
        return (b66[]) f.clone();
    }
}
