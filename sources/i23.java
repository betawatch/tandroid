// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i23 {
    public static final i23 a;
    public static final i23 b;
    public static final i23 c;
    public static final i23 d;
    public static final i23 e;
    public static final /* synthetic */ i23[] f;

    static {
        i23 i23Var = new i23("CPU_ACQUIRED", 0);
        a = i23Var;
        i23 i23Var2 = new i23("BLOCKING", 1);
        b = i23Var2;
        i23 i23Var3 = new i23("PARKING", 2);
        c = i23Var3;
        i23 i23Var4 = new i23("DORMANT", 3);
        d = i23Var4;
        i23 i23Var5 = new i23("TERMINATED", 4);
        e = i23Var5;
        f = new i23[]{i23Var, i23Var2, i23Var3, i23Var4, i23Var5};
    }

    public static i23 valueOf(String str) {
        return (i23) Enum.valueOf(i23.class, str);
    }

    public static i23[] values() {
        return (i23[]) f.clone();
    }
}
