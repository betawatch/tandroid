// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n02 {
    public static final n02 a;
    public static final n02 b;
    public static final n02 c;
    public static final n02 d;
    public static final n02 e;
    public static final n02 f;
    public static final /* synthetic */ n02[] h;

    static {
        n02 n02Var = new n02("VOICE", 0);
        a = n02Var;
        n02 n02Var2 = new n02("VIDEO", 1);
        b = n02Var2;
        n02 n02Var3 = new n02("STICKER", 2);
        c = n02Var3;
        n02 n02Var4 = new n02("KEYBOARD", 3);
        d = n02Var4;
        n02 n02Var5 = new n02("SMILE", 4);
        e = n02Var5;
        n02 n02Var6 = new n02("GIF", 5);
        f = n02Var6;
        h = new n02[]{n02Var, n02Var2, n02Var3, n02Var4, n02Var5, n02Var6};
    }

    public static n02 valueOf(String str) {
        return (n02) Enum.valueOf(n02.class, str);
    }

    public static n02[] values() {
        return (n02[]) h.clone();
    }
}
