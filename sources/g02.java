// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class g02 {
    public static final g02 a;
    public static final g02 b;
    public static final g02 c;
    public static final g02 d;
    public static final g02 e;
    public static final g02 f;
    public static final /* synthetic */ g02[] h;

    static {
        g02 g02Var = new g02("VOICE", 0);
        a = g02Var;
        g02 g02Var2 = new g02("VIDEO", 1);
        b = g02Var2;
        g02 g02Var3 = new g02("STICKER", 2);
        c = g02Var3;
        g02 g02Var4 = new g02("KEYBOARD", 3);
        d = g02Var4;
        g02 g02Var5 = new g02("SMILE", 4);
        e = g02Var5;
        g02 g02Var6 = new g02("GIF", 5);
        f = g02Var6;
        h = new g02[]{g02Var, g02Var2, g02Var3, g02Var4, g02Var5, g02Var6};
    }

    public static g02 valueOf(String str) {
        return (g02) Enum.valueOf(g02.class, str);
    }

    public static g02[] values() {
        return (g02[]) h.clone();
    }
}
