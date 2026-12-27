// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e22 {
    public static final e22 a;
    public static final e22 b;
    public static final e22 c;
    public static final e22 d;
    public static final e22 e;
    public static final e22 f;
    public static final /* synthetic */ e22[] h;

    static {
        e22 e22Var = new e22("VOICE", 0);
        a = e22Var;
        e22 e22Var2 = new e22("VIDEO", 1);
        b = e22Var2;
        e22 e22Var3 = new e22("STICKER", 2);
        c = e22Var3;
        e22 e22Var4 = new e22("KEYBOARD", 3);
        d = e22Var4;
        e22 e22Var5 = new e22("SMILE", 4);
        e = e22Var5;
        e22 e22Var6 = new e22("GIF", 5);
        f = e22Var6;
        h = new e22[]{e22Var, e22Var2, e22Var3, e22Var4, e22Var5, e22Var6};
    }

    public static e22 valueOf(String str) {
        return (e22) Enum.valueOf(e22.class, str);
    }

    public static e22[] values() {
        return (e22[]) h.clone();
    }
}
