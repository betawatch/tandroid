// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f02 {
    public static final f02 a;
    public static final f02 b;
    public static final f02 c;
    public static final f02 d;
    public static final f02 e;
    public static final f02 f;
    public static final /* synthetic */ f02[] h;

    static {
        f02 f02Var = new f02("VOICE", 0);
        a = f02Var;
        f02 f02Var2 = new f02("VIDEO", 1);
        b = f02Var2;
        f02 f02Var3 = new f02("STICKER", 2);
        c = f02Var3;
        f02 f02Var4 = new f02("KEYBOARD", 3);
        d = f02Var4;
        f02 f02Var5 = new f02("SMILE", 4);
        e = f02Var5;
        f02 f02Var6 = new f02("GIF", 5);
        f = f02Var6;
        h = new f02[]{f02Var, f02Var2, f02Var3, f02Var4, f02Var5, f02Var6};
    }

    public static f02 valueOf(String str) {
        return (f02) Enum.valueOf(f02.class, str);
    }

    public static f02[] values() {
        return (f02[]) h.clone();
    }
}
