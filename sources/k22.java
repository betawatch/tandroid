// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k22 {
    public static final k22 a;
    public static final k22 b;
    public static final k22 c;
    public static final k22 d;
    public static final k22 e;
    public static final k22 f;
    public static final /* synthetic */ k22[] h;

    static {
        k22 k22Var = new k22("VOICE", 0);
        a = k22Var;
        k22 k22Var2 = new k22("VIDEO", 1);
        b = k22Var2;
        k22 k22Var3 = new k22("STICKER", 2);
        c = k22Var3;
        k22 k22Var4 = new k22("KEYBOARD", 3);
        d = k22Var4;
        k22 k22Var5 = new k22("SMILE", 4);
        e = k22Var5;
        k22 k22Var6 = new k22("GIF", 5);
        f = k22Var6;
        h = new k22[]{k22Var, k22Var2, k22Var3, k22Var4, k22Var5, k22Var6};
    }

    public static k22 valueOf(String str) {
        return (k22) Enum.valueOf(k22.class, str);
    }

    public static k22[] values() {
        return (k22[]) h.clone();
    }
}
