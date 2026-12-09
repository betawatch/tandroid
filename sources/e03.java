// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e03 {
    public static final e03 a;
    public static final e03 b;
    public static final /* synthetic */ e03[] c;

    static {
        e03 e03Var = new e03("DEFAULT", 0);
        a = e03Var;
        e03 e03Var2 = new e03("LAZY", 1);
        e03 e03Var3 = new e03("ATOMIC", 2);
        b = e03Var3;
        c = new e03[]{e03Var, e03Var2, e03Var3, new e03("UNDISPATCHED", 3)};
    }

    public static e03 valueOf(String str) {
        return (e03) Enum.valueOf(e03.class, str);
    }

    public static e03[] values() {
        return (e03[]) c.clone();
    }
}
