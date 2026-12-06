// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class h40 {
    public static final h40 a;
    public static final h40 b;
    public static final /* synthetic */ h40[] c;

    static {
        h40 h40Var = new h40("DISABLED", 0);
        a = h40Var;
        h40 h40Var2 = new h40("RNNOISE", 1);
        b = h40Var2;
        c = new h40[]{h40Var, h40Var2};
    }

    public static h40 valueOf(String str) {
        return (h40) Enum.valueOf(h40.class, str);
    }

    public static h40[] values() {
        return (h40[]) c.clone();
    }
}
