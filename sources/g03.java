// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class g03 {
    public static final g03 a;
    public static final g03 b;
    public static final g03 c;
    public static final g03 d;
    public static final g03 e;
    public static final /* synthetic */ g03[] f;

    static {
        g03 g03Var = new g03("CPU_ACQUIRED", 0);
        a = g03Var;
        g03 g03Var2 = new g03("BLOCKING", 1);
        b = g03Var2;
        g03 g03Var3 = new g03("PARKING", 2);
        c = g03Var3;
        g03 g03Var4 = new g03("DORMANT", 3);
        d = g03Var4;
        g03 g03Var5 = new g03("TERMINATED", 4);
        e = g03Var5;
        f = new g03[]{g03Var, g03Var2, g03Var3, g03Var4, g03Var5};
    }

    public static g03 valueOf(String str) {
        return (g03) Enum.valueOf(g03.class, str);
    }

    public static g03[] values() {
        return (g03[]) f.clone();
    }
}
