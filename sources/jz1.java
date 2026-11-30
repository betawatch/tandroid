// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jz1 {
    public static final jz1 a;
    public static final jz1 b;
    public static final jz1 c;
    public static final jz1 d;
    public static final jz1 e;
    public static final jz1 f;
    public static final /* synthetic */ jz1[] h;

    static {
        jz1 jz1Var = new jz1("VOICE", 0);
        a = jz1Var;
        jz1 jz1Var2 = new jz1("VIDEO", 1);
        b = jz1Var2;
        jz1 jz1Var3 = new jz1("STICKER", 2);
        c = jz1Var3;
        jz1 jz1Var4 = new jz1("KEYBOARD", 3);
        d = jz1Var4;
        jz1 jz1Var5 = new jz1("SMILE", 4);
        e = jz1Var5;
        jz1 jz1Var6 = new jz1("GIF", 5);
        f = jz1Var6;
        h = new jz1[]{jz1Var, jz1Var2, jz1Var3, jz1Var4, jz1Var5, jz1Var6};
    }

    public static jz1 valueOf(String str) {
        return (jz1) Enum.valueOf(jz1.class, str);
    }

    public static jz1[] values() {
        return (jz1[]) h.clone();
    }
}
