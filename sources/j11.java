// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class j11 {
    public static final j11 a;
    public static final j11 b;
    public static final j11 c;
    public static final /* synthetic */ j11[] d;

    static {
        j11 j11Var = new j11("SUSPEND", 0);
        a = j11Var;
        j11 j11Var2 = new j11("DROP_OLDEST", 1);
        b = j11Var2;
        j11 j11Var3 = new j11("DROP_LATEST", 2);
        c = j11Var3;
        d = new j11[]{j11Var, j11Var2, j11Var3};
    }

    public static j11 valueOf(String str) {
        return (j11) Enum.valueOf(j11.class, str);
    }

    public static j11[] values() {
        return (j11[]) d.clone();
    }
}
