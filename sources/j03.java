// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class j03 {
    public static final j03 a;
    public static final j03 b;
    public static final j03 c;
    public static final j03 d;
    public static final j03 e;
    public static final /* synthetic */ j03[] f;

    static {
        j03 j03Var = new j03("CPU_ACQUIRED", 0);
        a = j03Var;
        j03 j03Var2 = new j03("BLOCKING", 1);
        b = j03Var2;
        j03 j03Var3 = new j03("PARKING", 2);
        c = j03Var3;
        j03 j03Var4 = new j03("DORMANT", 3);
        d = j03Var4;
        j03 j03Var5 = new j03("TERMINATED", 4);
        e = j03Var5;
        f = new j03[]{j03Var, j03Var2, j03Var3, j03Var4, j03Var5};
    }

    public static j03 valueOf(String str) {
        return (j03) Enum.valueOf(j03.class, str);
    }

    public static j03[] values() {
        return (j03[]) f.clone();
    }
}
