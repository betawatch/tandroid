// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o23 {
    public static final o23 a;
    public static final o23 b;
    public static final o23 c;
    public static final o23 d;
    public static final o23 e;
    public static final /* synthetic */ o23[] f;

    static {
        o23 o23Var = new o23("CPU_ACQUIRED", 0);
        a = o23Var;
        o23 o23Var2 = new o23("BLOCKING", 1);
        b = o23Var2;
        o23 o23Var3 = new o23("PARKING", 2);
        c = o23Var3;
        o23 o23Var4 = new o23("DORMANT", 3);
        d = o23Var4;
        o23 o23Var5 = new o23("TERMINATED", 4);
        e = o23Var5;
        f = new o23[]{o23Var, o23Var2, o23Var3, o23Var4, o23Var5};
    }

    public static o23 valueOf(String str) {
        return (o23) Enum.valueOf(o23.class, str);
    }

    public static o23[] values() {
        return (o23[]) f.clone();
    }
}
