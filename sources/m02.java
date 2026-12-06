// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m02 {
    public static final m02 a;
    public static final m02 b;
    public static final m02 c;
    public static final m02 d;
    public static final m02 e;
    public static final m02 f;
    public static final /* synthetic */ m02[] h;

    static {
        m02 m02Var = new m02("VOICE", 0);
        a = m02Var;
        m02 m02Var2 = new m02("VIDEO", 1);
        b = m02Var2;
        m02 m02Var3 = new m02("STICKER", 2);
        c = m02Var3;
        m02 m02Var4 = new m02("KEYBOARD", 3);
        d = m02Var4;
        m02 m02Var5 = new m02("SMILE", 4);
        e = m02Var5;
        m02 m02Var6 = new m02("GIF", 5);
        f = m02Var6;
        h = new m02[]{m02Var, m02Var2, m02Var3, m02Var4, m02Var5, m02Var6};
    }

    public static m02 valueOf(String str) {
        return (m02) Enum.valueOf(m02.class, str);
    }

    public static m02[] values() {
        return (m02[]) h.clone();
    }
}
