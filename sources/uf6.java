// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uf6 {
    public static final uf6 a;
    public static final uf6 b;
    public static final uf6 c;
    public static final uf6 d;
    public static final uf6 e;
    public static final /* synthetic */ uf6[] f;

    static {
        uf6 uf6Var = new uf6("DESTROYED", 0);
        a = uf6Var;
        uf6 uf6Var2 = new uf6("INITIALIZED", 1);
        b = uf6Var2;
        uf6 uf6Var3 = new uf6("CREATED", 2);
        c = uf6Var3;
        uf6 uf6Var4 = new uf6("STARTED", 3);
        d = uf6Var4;
        uf6 uf6Var5 = new uf6("RESUMED", 4);
        e = uf6Var5;
        f = new uf6[]{uf6Var, uf6Var2, uf6Var3, uf6Var4, uf6Var5};
    }

    public static uf6 valueOf(String str) {
        return (uf6) Enum.valueOf(uf6.class, str);
    }

    public static uf6[] values() {
        return (uf6[]) f.clone();
    }
}
