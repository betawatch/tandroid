// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
