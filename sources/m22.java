// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m22 {
    public static final m22 a;
    public static final m22 b;
    public static final m22 c;
    public static final m22 d;
    public static final m22 e;
    public static final m22 f;
    public static final /* synthetic */ m22[] h;

    static {
        m22 m22Var = new m22("VOICE", 0);
        a = m22Var;
        m22 m22Var2 = new m22("VIDEO", 1);
        b = m22Var2;
        m22 m22Var3 = new m22("STICKER", 2);
        c = m22Var3;
        m22 m22Var4 = new m22("KEYBOARD", 3);
        d = m22Var4;
        m22 m22Var5 = new m22("SMILE", 4);
        e = m22Var5;
        m22 m22Var6 = new m22("GIF", 5);
        f = m22Var6;
        h = new m22[]{m22Var, m22Var2, m22Var3, m22Var4, m22Var5, m22Var6};
    }

    public static m22 valueOf(String str) {
        return (m22) Enum.valueOf(m22.class, str);
    }

    public static m22[] values() {
        return (m22[]) h.clone();
    }
}
