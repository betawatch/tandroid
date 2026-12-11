// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b03 {
    public static final b03 a;
    public static final b03 b;
    public static final /* synthetic */ b03[] c;

    static {
        b03 b03Var = new b03("DEFAULT", 0);
        a = b03Var;
        b03 b03Var2 = new b03("LAZY", 1);
        b03 b03Var3 = new b03("ATOMIC", 2);
        b = b03Var3;
        c = new b03[]{b03Var, b03Var2, b03Var3, new b03("UNDISPATCHED", 3)};
    }

    public static b03 valueOf(String str) {
        return (b03) Enum.valueOf(b03.class, str);
    }

    public static b03[] values() {
        return (b03[]) c.clone();
    }
}
