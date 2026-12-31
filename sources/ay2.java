// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ay2 {
    public static final ay2 a;
    public static final ay2 b;
    public static final ay2 c;
    public static final ay2 d;
    public static final ay2 e;
    public static final /* synthetic */ ay2[] f;

    static {
        ay2 ay2Var = new ay2("CPU_ACQUIRED", 0);
        a = ay2Var;
        ay2 ay2Var2 = new ay2("BLOCKING", 1);
        b = ay2Var2;
        ay2 ay2Var3 = new ay2("PARKING", 2);
        c = ay2Var3;
        ay2 ay2Var4 = new ay2("DORMANT", 3);
        d = ay2Var4;
        ay2 ay2Var5 = new ay2("TERMINATED", 4);
        e = ay2Var5;
        f = new ay2[]{ay2Var, ay2Var2, ay2Var3, ay2Var4, ay2Var5};
    }

    public static ay2 valueOf(String str) {
        return (ay2) Enum.valueOf(ay2.class, str);
    }

    public static ay2[] values() {
        return (ay2[]) f.clone();
    }
}
