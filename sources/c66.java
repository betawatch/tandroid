// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c66 {
    public static final c66 a;
    public static final c66 b;
    public static final c66 c;
    public static final c66 d;
    public static final c66 e;
    public static final /* synthetic */ c66[] f;

    static {
        c66 c66Var = new c66("DESTROYED", 0);
        a = c66Var;
        c66 c66Var2 = new c66("INITIALIZED", 1);
        b = c66Var2;
        c66 c66Var3 = new c66("CREATED", 2);
        c = c66Var3;
        c66 c66Var4 = new c66("STARTED", 3);
        d = c66Var4;
        c66 c66Var5 = new c66("RESUMED", 4);
        e = c66Var5;
        f = new c66[]{c66Var, c66Var2, c66Var3, c66Var4, c66Var5};
    }

    public static c66 valueOf(String str) {
        return (c66) Enum.valueOf(c66.class, str);
    }

    public static c66[] values() {
        return (c66[]) f.clone();
    }
}
