// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class a50 {
    public static final a50 a;
    public static final a50 b;
    public static final /* synthetic */ a50[] c;

    static {
        a50 a50Var = new a50("DISABLED", 0);
        a = a50Var;
        a50 a50Var2 = new a50("RNNOISE", 1);
        b = a50Var2;
        c = new a50[]{a50Var, a50Var2};
    }

    public static a50 valueOf(String str) {
        return (a50) Enum.valueOf(a50.class, str);
    }

    public static a50[] values() {
        return (a50[]) c.clone();
    }
}
