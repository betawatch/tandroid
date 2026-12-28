// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k02 {
    public static final k02 a;
    public static final k02 b;
    public static final k02 c;
    public static final k02 d;
    public static final k02 e;
    public static final k02 f;
    public static final /* synthetic */ k02[] h;

    static {
        k02 k02Var = new k02("VOICE", 0);
        a = k02Var;
        k02 k02Var2 = new k02("VIDEO", 1);
        b = k02Var2;
        k02 k02Var3 = new k02("STICKER", 2);
        c = k02Var3;
        k02 k02Var4 = new k02("KEYBOARD", 3);
        d = k02Var4;
        k02 k02Var5 = new k02("SMILE", 4);
        e = k02Var5;
        k02 k02Var6 = new k02("GIF", 5);
        f = k02Var6;
        h = new k02[]{k02Var, k02Var2, k02Var3, k02Var4, k02Var5, k02Var6};
    }

    public static k02 valueOf(String str) {
        return (k02) Enum.valueOf(k02.class, str);
    }

    public static k02[] values() {
        return (k02[]) h.clone();
    }
}
