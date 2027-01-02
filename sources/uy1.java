// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uy1 {
    public static final uy1 a;
    public static final uy1 b;
    public static final uy1 c;
    public static final uy1 d;
    public static final uy1 e;
    public static final uy1 f;
    public static final /* synthetic */ uy1[] h;

    static {
        uy1 uy1Var = new uy1("VOICE", 0);
        a = uy1Var;
        uy1 uy1Var2 = new uy1("VIDEO", 1);
        b = uy1Var2;
        uy1 uy1Var3 = new uy1("STICKER", 2);
        c = uy1Var3;
        uy1 uy1Var4 = new uy1("KEYBOARD", 3);
        d = uy1Var4;
        uy1 uy1Var5 = new uy1("SMILE", 4);
        e = uy1Var5;
        uy1 uy1Var6 = new uy1("GIF", 5);
        f = uy1Var6;
        h = new uy1[]{uy1Var, uy1Var2, uy1Var3, uy1Var4, uy1Var5, uy1Var6};
    }

    public static uy1 valueOf(String str) {
        return (uy1) Enum.valueOf(uy1.class, str);
    }

    public static uy1[] values() {
        return (uy1[]) h.clone();
    }
}
