// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h02 {
    public static final h02 a;
    public static final h02 b;
    public static final h02 c;
    public static final h02 d;
    public static final h02 e;
    public static final h02 f;
    public static final /* synthetic */ h02[] h;

    static {
        h02 h02Var = new h02("VOICE", 0);
        a = h02Var;
        h02 h02Var2 = new h02("VIDEO", 1);
        b = h02Var2;
        h02 h02Var3 = new h02("STICKER", 2);
        c = h02Var3;
        h02 h02Var4 = new h02("KEYBOARD", 3);
        d = h02Var4;
        h02 h02Var5 = new h02("SMILE", 4);
        e = h02Var5;
        h02 h02Var6 = new h02("GIF", 5);
        f = h02Var6;
        h = new h02[]{h02Var, h02Var2, h02Var3, h02Var4, h02Var5, h02Var6};
    }

    public static h02 valueOf(String str) {
        return (h02) Enum.valueOf(h02.class, str);
    }

    public static h02[] values() {
        return (h02[]) h.clone();
    }
}
