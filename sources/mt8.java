// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mt8 {
    public static final mt8 a;
    public static final mt8 b;
    public static final mt8 c;
    public static final /* synthetic */ mt8[] d;

    static {
        mt8 mt8Var = new mt8("DEFAULT", 0);
        a = mt8Var;
        mt8 mt8Var2 = new mt8("VERY_LOW", 1);
        b = mt8Var2;
        mt8 mt8Var3 = new mt8("HIGHEST", 2);
        c = mt8Var3;
        d = new mt8[]{mt8Var, mt8Var2, mt8Var3};
    }

    public static mt8 valueOf(String str) {
        return (mt8) Enum.valueOf(mt8.class, str);
    }

    public static mt8[] values() {
        return (mt8[]) d.clone();
    }
}
