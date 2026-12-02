// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class uz1 {
    public static final uz1 a;
    public static final uz1 b;
    public static final uz1 c;
    public static final uz1 d;
    public static final uz1 e;
    public static final uz1 f;
    public static final /* synthetic */ uz1[] h;

    static {
        uz1 uz1Var = new uz1("VOICE", 0);
        a = uz1Var;
        uz1 uz1Var2 = new uz1("VIDEO", 1);
        b = uz1Var2;
        uz1 uz1Var3 = new uz1("STICKER", 2);
        c = uz1Var3;
        uz1 uz1Var4 = new uz1("KEYBOARD", 3);
        d = uz1Var4;
        uz1 uz1Var5 = new uz1("SMILE", 4);
        e = uz1Var5;
        uz1 uz1Var6 = new uz1("GIF", 5);
        f = uz1Var6;
        h = new uz1[]{uz1Var, uz1Var2, uz1Var3, uz1Var4, uz1Var5, uz1Var6};
    }

    public static uz1 valueOf(String str) {
        return (uz1) Enum.valueOf(uz1.class, str);
    }

    public static uz1[] values() {
        return (uz1[]) h.clone();
    }
}
