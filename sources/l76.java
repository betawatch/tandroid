// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class l76 {
    public static final l76 a;
    public static final l76 b;
    public static final l76 c;
    public static final l76 d;
    public static final l76 e;
    public static final /* synthetic */ l76[] f;

    static {
        l76 l76Var = new l76("DESTROYED", 0);
        a = l76Var;
        l76 l76Var2 = new l76("INITIALIZED", 1);
        b = l76Var2;
        l76 l76Var3 = new l76("CREATED", 2);
        c = l76Var3;
        l76 l76Var4 = new l76("STARTED", 3);
        d = l76Var4;
        l76 l76Var5 = new l76("RESUMED", 4);
        e = l76Var5;
        f = new l76[]{l76Var, l76Var2, l76Var3, l76Var4, l76Var5};
    }

    public static l76 valueOf(String str) {
        return (l76) Enum.valueOf(l76.class, str);
    }

    public static l76[] values() {
        return (l76[]) f.clone();
    }
}
