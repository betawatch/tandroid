// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b21 {
    public static final b21 a;
    public static final b21 b;
    public static final b21 c;
    public static final /* synthetic */ b21[] d;

    static {
        b21 b21Var = new b21("SUSPEND", 0);
        a = b21Var;
        b21 b21Var2 = new b21("DROP_OLDEST", 1);
        b = b21Var2;
        b21 b21Var3 = new b21("DROP_LATEST", 2);
        c = b21Var3;
        d = new b21[]{b21Var, b21Var2, b21Var3};
    }

    public static b21 valueOf(String str) {
        return (b21) Enum.valueOf(b21.class, str);
    }

    public static b21[] values() {
        return (b21[]) d.clone();
    }
}
