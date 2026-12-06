// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ap5 {
    public static final ap5 a;
    public static final ap5 b;
    public static final /* synthetic */ ap5[] c;

    static {
        ap5 ap5Var = new ap5("BACK", 0);
        a = ap5Var;
        ap5 ap5Var2 = new ap5("MENU", 1);
        b = ap5Var2;
        c = new ap5[]{ap5Var, ap5Var2};
    }

    public static ap5 valueOf(String str) {
        return (ap5) Enum.valueOf(ap5.class, str);
    }

    public static ap5[] values() {
        return (ap5[]) c.clone();
    }
}
