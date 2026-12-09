// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q02 {
    public static final q02 a;
    public static final q02 b;
    public static final q02 c;
    public static final q02 d;
    public static final q02 e;
    public static final q02 f;
    public static final /* synthetic */ q02[] h;

    static {
        q02 q02Var = new q02("VOICE", 0);
        a = q02Var;
        q02 q02Var2 = new q02("VIDEO", 1);
        b = q02Var2;
        q02 q02Var3 = new q02("STICKER", 2);
        c = q02Var3;
        q02 q02Var4 = new q02("KEYBOARD", 3);
        d = q02Var4;
        q02 q02Var5 = new q02("SMILE", 4);
        e = q02Var5;
        q02 q02Var6 = new q02("GIF", 5);
        f = q02Var6;
        h = new q02[]{q02Var, q02Var2, q02Var3, q02Var4, q02Var5, q02Var6};
    }

    public static q02 valueOf(String str) {
        return (q02) Enum.valueOf(q02.class, str);
    }

    public static q02[] values() {
        return (q02[]) h.clone();
    }
}
