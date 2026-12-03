// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class i02 {
    public static final i02 a;
    public static final i02 b;
    public static final i02 c;
    public static final i02 d;
    public static final i02 e;
    public static final i02 f;
    public static final /* synthetic */ i02[] h;

    static {
        i02 i02Var = new i02("VOICE", 0);
        a = i02Var;
        i02 i02Var2 = new i02("VIDEO", 1);
        b = i02Var2;
        i02 i02Var3 = new i02("STICKER", 2);
        c = i02Var3;
        i02 i02Var4 = new i02("KEYBOARD", 3);
        d = i02Var4;
        i02 i02Var5 = new i02("SMILE", 4);
        e = i02Var5;
        i02 i02Var6 = new i02("GIF", 5);
        f = i02Var6;
        h = new i02[]{i02Var, i02Var2, i02Var3, i02Var4, i02Var5, i02Var6};
    }

    public static i02 valueOf(String str) {
        return (i02) Enum.valueOf(i02.class, str);
    }

    public static i02[] values() {
        return (i02[]) h.clone();
    }
}
