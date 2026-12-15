// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class o96 {
    public static final o96 a;
    public static final o96 b;
    public static final o96 c;
    public static final o96 d;
    public static final o96 e;
    public static final /* synthetic */ o96[] f;

    static {
        o96 o96Var = new o96("DESTROYED", 0);
        a = o96Var;
        o96 o96Var2 = new o96("INITIALIZED", 1);
        b = o96Var2;
        o96 o96Var3 = new o96("CREATED", 2);
        c = o96Var3;
        o96 o96Var4 = new o96("STARTED", 3);
        d = o96Var4;
        o96 o96Var5 = new o96("RESUMED", 4);
        e = o96Var5;
        f = new o96[]{o96Var, o96Var2, o96Var3, o96Var4, o96Var5};
    }

    public static o96 valueOf(String str) {
        return (o96) Enum.valueOf(o96.class, str);
    }

    public static o96[] values() {
        return (o96[]) f.clone();
    }
}
