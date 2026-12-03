// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qz2 {
    public static final qz2 a;
    public static final qz2 b;
    public static final qz2 c;
    public static final qz2 d;
    public static final qz2 e;
    public static final /* synthetic */ qz2[] f;

    static {
        qz2 qz2Var = new qz2("CPU_ACQUIRED", 0);
        a = qz2Var;
        qz2 qz2Var2 = new qz2("BLOCKING", 1);
        b = qz2Var2;
        qz2 qz2Var3 = new qz2("PARKING", 2);
        c = qz2Var3;
        qz2 qz2Var4 = new qz2("DORMANT", 3);
        d = qz2Var4;
        qz2 qz2Var5 = new qz2("TERMINATED", 4);
        e = qz2Var5;
        f = new qz2[]{qz2Var, qz2Var2, qz2Var3, qz2Var4, qz2Var5};
    }

    public static qz2 valueOf(String str) {
        return (qz2) Enum.valueOf(qz2.class, str);
    }

    public static qz2[] values() {
        return (qz2[]) f.clone();
    }
}
