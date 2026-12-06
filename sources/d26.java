// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d26 {
    public static final d26 a;
    public static final d26 b;
    public static final d26 c;
    public static final d26 d;
    public static final /* synthetic */ d26[] e;

    static {
        d26 d26Var = new d26("STATE_FULLY_HIDDEN", 0);
        a = d26Var;
        d26 d26Var2 = new d26("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = d26Var2;
        d26 d26Var3 = new d26("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = d26Var3;
        d26 d26Var4 = new d26("STATE_FULLY_VISIBLE", 3);
        d = d26Var4;
        e = new d26[]{d26Var, d26Var2, d26Var3, d26Var4};
    }

    public static d26 valueOf(String str) {
        return (d26) Enum.valueOf(d26.class, str);
    }

    public static d26[] values() {
        return (d26[]) e.clone();
    }
}
