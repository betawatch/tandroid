// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ax2 {
    public static final ax2 a;
    public static final ax2 b;
    public static final ax2 c;
    public static final ax2 d;
    public static final ax2 e;
    public static final /* synthetic */ ax2[] f;

    static {
        ax2 ax2Var = new ax2("CPU_ACQUIRED", 0);
        a = ax2Var;
        ax2 ax2Var2 = new ax2("BLOCKING", 1);
        b = ax2Var2;
        ax2 ax2Var3 = new ax2("PARKING", 2);
        c = ax2Var3;
        ax2 ax2Var4 = new ax2("DORMANT", 3);
        d = ax2Var4;
        ax2 ax2Var5 = new ax2("TERMINATED", 4);
        e = ax2Var5;
        f = new ax2[]{ax2Var, ax2Var2, ax2Var3, ax2Var4, ax2Var5};
    }

    public static ax2 valueOf(String str) {
        return (ax2) Enum.valueOf(ax2.class, str);
    }

    public static ax2[] values() {
        return (ax2[]) f.clone();
    }
}
