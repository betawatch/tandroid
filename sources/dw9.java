// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class dw9 {
    public static final dw9 a;
    public static final dw9 b;
    public static final dw9 c;
    public static final /* synthetic */ dw9[] d;

    static {
        dw9 dw9Var = new dw9("HIGH", 0);
        a = dw9Var;
        dw9 dw9Var2 = new dw9("MEDIUM", 1);
        b = dw9Var2;
        dw9 dw9Var3 = new dw9("LOW", 2);
        c = dw9Var3;
        d = new dw9[]{dw9Var, dw9Var2, dw9Var3};
    }

    public static dw9 valueOf(String str) {
        return (dw9) Enum.valueOf(dw9.class, str);
    }

    public static dw9[] values() {
        return (dw9[]) d.clone();
    }
}
