// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l02 {
    public static final l02 a;
    public static final l02 b;
    public static final l02 c;
    public static final l02 d;
    public static final l02 e;
    public static final l02 f;
    public static final /* synthetic */ l02[] h;

    static {
        l02 l02Var = new l02("VOICE", 0);
        a = l02Var;
        l02 l02Var2 = new l02("VIDEO", 1);
        b = l02Var2;
        l02 l02Var3 = new l02("STICKER", 2);
        c = l02Var3;
        l02 l02Var4 = new l02("KEYBOARD", 3);
        d = l02Var4;
        l02 l02Var5 = new l02("SMILE", 4);
        e = l02Var5;
        l02 l02Var6 = new l02("GIF", 5);
        f = l02Var6;
        h = new l02[]{l02Var, l02Var2, l02Var3, l02Var4, l02Var5, l02Var6};
    }

    public static l02 valueOf(String str) {
        return (l02) Enum.valueOf(l02.class, str);
    }

    public static l02[] values() {
        return (l02[]) h.clone();
    }
}
