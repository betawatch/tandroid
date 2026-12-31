// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fy2 {
    public static final fy2 a;
    public static final fy2 b;
    public static final /* synthetic */ fy2[] c;

    static {
        fy2 fy2Var = new fy2("DEFAULT", 0);
        a = fy2Var;
        fy2 fy2Var2 = new fy2("LAZY", 1);
        fy2 fy2Var3 = new fy2("ATOMIC", 2);
        b = fy2Var3;
        c = new fy2[]{fy2Var, fy2Var2, fy2Var3, new fy2("UNDISPATCHED", 3)};
    }

    public static fy2 valueOf(String str) {
        return (fy2) Enum.valueOf(fy2.class, str);
    }

    public static fy2[] values() {
        return (fy2[]) c.clone();
    }
}
