// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i46 {
    public static final i46 a;
    public static final i46 b;
    public static final i46 c;
    public static final i46 d;
    public static final i46 e;
    public static final /* synthetic */ i46[] f;

    static {
        i46 i46Var = new i46("DESTROYED", 0);
        a = i46Var;
        i46 i46Var2 = new i46("INITIALIZED", 1);
        b = i46Var2;
        i46 i46Var3 = new i46("CREATED", 2);
        c = i46Var3;
        i46 i46Var4 = new i46("STARTED", 3);
        d = i46Var4;
        i46 i46Var5 = new i46("RESUMED", 4);
        e = i46Var5;
        f = new i46[]{i46Var, i46Var2, i46Var3, i46Var4, i46Var5};
    }

    public static i46 valueOf(String str) {
        return (i46) Enum.valueOf(i46.class, str);
    }

    public static i46[] values() {
        return (i46[]) f.clone();
    }
}
