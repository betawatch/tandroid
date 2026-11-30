// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dy2 {
    public static final dy2 a;
    public static final dy2 b;
    public static final dy2 c;
    public static final dy2 d;
    public static final dy2 e;
    public static final /* synthetic */ dy2[] f;

    static {
        dy2 dy2Var = new dy2("CPU_ACQUIRED", 0);
        a = dy2Var;
        dy2 dy2Var2 = new dy2("BLOCKING", 1);
        b = dy2Var2;
        dy2 dy2Var3 = new dy2("PARKING", 2);
        c = dy2Var3;
        dy2 dy2Var4 = new dy2("DORMANT", 3);
        d = dy2Var4;
        dy2 dy2Var5 = new dy2("TERMINATED", 4);
        e = dy2Var5;
        f = new dy2[]{dy2Var, dy2Var2, dy2Var3, dy2Var4, dy2Var5};
    }

    public static dy2 valueOf(String str) {
        return (dy2) Enum.valueOf(dy2.class, str);
    }

    public static dy2[] values() {
        return (dy2[]) f.clone();
    }
}
