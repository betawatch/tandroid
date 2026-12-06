// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uz2 {
    public static final uz2 a;
    public static final uz2 b;
    public static final uz2 c;
    public static final uz2 d;
    public static final uz2 e;
    public static final /* synthetic */ uz2[] f;

    static {
        uz2 uz2Var = new uz2("CPU_ACQUIRED", 0);
        a = uz2Var;
        uz2 uz2Var2 = new uz2("BLOCKING", 1);
        b = uz2Var2;
        uz2 uz2Var3 = new uz2("PARKING", 2);
        c = uz2Var3;
        uz2 uz2Var4 = new uz2("DORMANT", 3);
        d = uz2Var4;
        uz2 uz2Var5 = new uz2("TERMINATED", 4);
        e = uz2Var5;
        f = new uz2[]{uz2Var, uz2Var2, uz2Var3, uz2Var4, uz2Var5};
    }

    public static uz2 valueOf(String str) {
        return (uz2) Enum.valueOf(uz2.class, str);
    }

    public static uz2[] values() {
        return (uz2[]) f.clone();
    }
}
