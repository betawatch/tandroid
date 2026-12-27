// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h23 {
    public static final h23 a;
    public static final h23 b;
    public static final h23 c;
    public static final h23 d;
    public static final h23 e;
    public static final /* synthetic */ h23[] f;

    static {
        h23 h23Var = new h23("CPU_ACQUIRED", 0);
        a = h23Var;
        h23 h23Var2 = new h23("BLOCKING", 1);
        b = h23Var2;
        h23 h23Var3 = new h23("PARKING", 2);
        c = h23Var3;
        h23 h23Var4 = new h23("DORMANT", 3);
        d = h23Var4;
        h23 h23Var5 = new h23("TERMINATED", 4);
        e = h23Var5;
        f = new h23[]{h23Var, h23Var2, h23Var3, h23Var4, h23Var5};
    }

    public static h23 valueOf(String str) {
        return (h23) Enum.valueOf(h23.class, str);
    }

    public static h23[] values() {
        return (h23[]) f.clone();
    }
}
