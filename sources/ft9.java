// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ft9 {
    public static final ft9 a;
    public static final ft9 b;
    public static final ft9 c;
    public static final /* synthetic */ ft9[] d;

    static {
        ft9 ft9Var = new ft9("HIGH", 0);
        a = ft9Var;
        ft9 ft9Var2 = new ft9("MEDIUM", 1);
        b = ft9Var2;
        ft9 ft9Var3 = new ft9("LOW", 2);
        c = ft9Var3;
        d = new ft9[]{ft9Var, ft9Var2, ft9Var3};
    }

    public static ft9 valueOf(String str) {
        return (ft9) Enum.valueOf(ft9.class, str);
    }

    public static ft9[] values() {
        return (ft9[]) d.clone();
    }
}
