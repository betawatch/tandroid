// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p96 {
    public static final p96 a;
    public static final p96 b;
    public static final p96 c;
    public static final p96 d;
    public static final p96 e;
    public static final /* synthetic */ p96[] f;

    static {
        p96 p96Var = new p96("DESTROYED", 0);
        a = p96Var;
        p96 p96Var2 = new p96("INITIALIZED", 1);
        b = p96Var2;
        p96 p96Var3 = new p96("CREATED", 2);
        c = p96Var3;
        p96 p96Var4 = new p96("STARTED", 3);
        d = p96Var4;
        p96 p96Var5 = new p96("RESUMED", 4);
        e = p96Var5;
        f = new p96[]{p96Var, p96Var2, p96Var3, p96Var4, p96Var5};
    }

    public static p96 valueOf(String str) {
        return (p96) Enum.valueOf(p96.class, str);
    }

    public static p96[] values() {
        return (p96[]) f.clone();
    }
}
