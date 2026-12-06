// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class cw9 {
    public static final cw9 a;
    public static final cw9 b;
    public static final /* synthetic */ cw9[] c;

    static {
        cw9 cw9Var = new cw9("FRONT", 0);
        a = cw9Var;
        cw9 cw9Var2 = new cw9("BACK", 1);
        b = cw9Var2;
        c = new cw9[]{cw9Var, cw9Var2};
    }

    public static cw9 valueOf(String str) {
        return (cw9) Enum.valueOf(cw9.class, str);
    }

    public static cw9[] values() {
        return (cw9[]) c.clone();
    }
}
