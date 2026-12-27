// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class u50 {
    public static final u50 a;
    public static final u50 b;
    public static final /* synthetic */ u50[] c;

    static {
        u50 u50Var = new u50("DISABLED", 0);
        a = u50Var;
        u50 u50Var2 = new u50("RNNOISE", 1);
        b = u50Var2;
        c = new u50[]{u50Var, u50Var2};
    }

    public static u50 valueOf(String str) {
        return (u50) Enum.valueOf(u50.class, str);
    }

    public static u50[] values() {
        return (u50[]) c.clone();
    }
}
