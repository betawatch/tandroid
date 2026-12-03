// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pz2 {
    public static final pz2 a;
    public static final pz2 b;
    public static final pz2 c;
    public static final pz2 d;
    public static final pz2 e;
    public static final /* synthetic */ pz2[] f;

    static {
        pz2 pz2Var = new pz2("CPU_ACQUIRED", 0);
        a = pz2Var;
        pz2 pz2Var2 = new pz2("BLOCKING", 1);
        b = pz2Var2;
        pz2 pz2Var3 = new pz2("PARKING", 2);
        c = pz2Var3;
        pz2 pz2Var4 = new pz2("DORMANT", 3);
        d = pz2Var4;
        pz2 pz2Var5 = new pz2("TERMINATED", 4);
        e = pz2Var5;
        f = new pz2[]{pz2Var, pz2Var2, pz2Var3, pz2Var4, pz2Var5};
    }

    public static pz2 valueOf(String str) {
        return (pz2) Enum.valueOf(pz2.class, str);
    }

    public static pz2[] values() {
        return (pz2[]) f.clone();
    }
}
