// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p12 {
    public static final p12 a;
    public static final p12 b;
    public static final p12 c;
    public static final p12 d;
    public static final p12 e;
    public static final p12 f;
    public static final /* synthetic */ p12[] h;

    static {
        p12 p12Var = new p12("VOICE", 0);
        a = p12Var;
        p12 p12Var2 = new p12("VIDEO", 1);
        b = p12Var2;
        p12 p12Var3 = new p12("STICKER", 2);
        c = p12Var3;
        p12 p12Var4 = new p12("KEYBOARD", 3);
        d = p12Var4;
        p12 p12Var5 = new p12("SMILE", 4);
        e = p12Var5;
        p12 p12Var6 = new p12("GIF", 5);
        f = p12Var6;
        h = new p12[]{p12Var, p12Var2, p12Var3, p12Var4, p12Var5, p12Var6};
    }

    public static p12 valueOf(String str) {
        return (p12) Enum.valueOf(p12.class, str);
    }

    public static p12[] values() {
        return (p12[]) h.clone();
    }
}
