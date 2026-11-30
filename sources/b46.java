// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class b46 {
    public static final b46 a;
    public static final b46 b;
    public static final b46 c;
    public static final b46 d;
    public static final b46 e;
    public static final /* synthetic */ b46[] f;

    static {
        b46 b46Var = new b46("DESTROYED", 0);
        a = b46Var;
        b46 b46Var2 = new b46("INITIALIZED", 1);
        b = b46Var2;
        b46 b46Var3 = new b46("CREATED", 2);
        c = b46Var3;
        b46 b46Var4 = new b46("STARTED", 3);
        d = b46Var4;
        b46 b46Var5 = new b46("RESUMED", 4);
        e = b46Var5;
        f = new b46[]{b46Var, b46Var2, b46Var3, b46Var4, b46Var5};
    }

    public static b46 valueOf(String str) {
        return (b46) Enum.valueOf(b46.class, str);
    }

    public static b46[] values() {
        return (b46[]) f.clone();
    }
}
