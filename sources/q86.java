// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class q86 {
    public static final q86 a;
    public static final q86 b;
    public static final q86 c;
    public static final q86 d;
    public static final q86 e;
    public static final /* synthetic */ q86[] f;

    static {
        q86 q86Var = new q86("DESTROYED", 0);
        a = q86Var;
        q86 q86Var2 = new q86("INITIALIZED", 1);
        b = q86Var2;
        q86 q86Var3 = new q86("CREATED", 2);
        c = q86Var3;
        q86 q86Var4 = new q86("STARTED", 3);
        d = q86Var4;
        q86 q86Var5 = new q86("RESUMED", 4);
        e = q86Var5;
        f = new q86[]{q86Var, q86Var2, q86Var3, q86Var4, q86Var5};
    }

    public static q86 valueOf(String str) {
        return (q86) Enum.valueOf(q86.class, str);
    }

    public static q86[] values() {
        return (q86[]) f.clone();
    }
}
