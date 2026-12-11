// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dq5 {
    public static final dq5 a;
    public static final dq5 b;
    public static final /* synthetic */ dq5[] c;

    static {
        dq5 dq5Var = new dq5("BACK", 0);
        a = dq5Var;
        dq5 dq5Var2 = new dq5("MENU", 1);
        b = dq5Var2;
        c = new dq5[]{dq5Var, dq5Var2};
    }

    public static dq5 valueOf(String str) {
        return (dq5) Enum.valueOf(dq5.class, str);
    }

    public static dq5[] values() {
        return (dq5[]) c.clone();
    }
}
