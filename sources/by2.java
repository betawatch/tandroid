// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class by2 {
    public static final by2 a;
    public static final by2 b;
    public static final by2 c;
    public static final by2 d;
    public static final by2 e;
    public static final /* synthetic */ by2[] f;

    static {
        by2 by2Var = new by2("CPU_ACQUIRED", 0);
        a = by2Var;
        by2 by2Var2 = new by2("BLOCKING", 1);
        b = by2Var2;
        by2 by2Var3 = new by2("PARKING", 2);
        c = by2Var3;
        by2 by2Var4 = new by2("DORMANT", 3);
        d = by2Var4;
        by2 by2Var5 = new by2("TERMINATED", 4);
        e = by2Var5;
        f = new by2[]{by2Var, by2Var2, by2Var3, by2Var4, by2Var5};
    }

    public static by2 valueOf(String str) {
        return (by2) Enum.valueOf(by2.class, str);
    }

    public static by2[] values() {
        return (by2[]) f.clone();
    }
}
