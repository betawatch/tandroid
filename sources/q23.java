// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q23 {
    public static final q23 a;
    public static final q23 b;
    public static final q23 c;
    public static final q23 d;
    public static final q23 e;
    public static final /* synthetic */ q23[] f;

    static {
        q23 q23Var = new q23("CPU_ACQUIRED", 0);
        a = q23Var;
        q23 q23Var2 = new q23("BLOCKING", 1);
        b = q23Var2;
        q23 q23Var3 = new q23("PARKING", 2);
        c = q23Var3;
        q23 q23Var4 = new q23("DORMANT", 3);
        d = q23Var4;
        q23 q23Var5 = new q23("TERMINATED", 4);
        e = q23Var5;
        f = new q23[]{q23Var, q23Var2, q23Var3, q23Var4, q23Var5};
    }

    public static q23 valueOf(String str) {
        return (q23) Enum.valueOf(q23.class, str);
    }

    public static q23[] values() {
        return (q23[]) f.clone();
    }
}
