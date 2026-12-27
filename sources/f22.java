// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f22 {
    public static final f22 a;
    public static final f22 b;
    public static final f22 c;
    public static final f22 d;
    public static final f22 e;
    public static final f22 f;
    public static final /* synthetic */ f22[] h;

    static {
        f22 f22Var = new f22("VOICE", 0);
        a = f22Var;
        f22 f22Var2 = new f22("VIDEO", 1);
        b = f22Var2;
        f22 f22Var3 = new f22("STICKER", 2);
        c = f22Var3;
        f22 f22Var4 = new f22("KEYBOARD", 3);
        d = f22Var4;
        f22 f22Var5 = new f22("SMILE", 4);
        e = f22Var5;
        f22 f22Var6 = new f22("GIF", 5);
        f = f22Var6;
        h = new f22[]{f22Var, f22Var2, f22Var3, f22Var4, f22Var5, f22Var6};
    }

    public static f22 valueOf(String str) {
        return (f22) Enum.valueOf(f22.class, str);
    }

    public static f22[] values() {
        return (f22[]) h.clone();
    }
}
